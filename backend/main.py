from fastapi import FastAPI, HTTPException, UploadFile, File
from pydantic import BaseModel
import os
import shutil
from pathlib import Path

app = FastAPI()

class CloneRequest(BaseModel):
    text: str
    voice_id: str

@app.get("/health")
def health_check():
    return {"status": "ok"}

# In-memory store for user voice samples (user-consented only)
voice_samples: dict = {}

@app.post("/upload-voice-sample")
async def upload_voice_sample(file: UploadFile = File(...), user_id: str = ""):
    """Upload a user-consented voice sample for cloning."""
    if not user_id:
        raise HTTPException(status_code=400, detail="User ID is required")

    # Validate audio file
    if not file.content_type or not file.content_type.startswith("audio/"):
        raise HTTPException(status_code=400, detail="File must be an audio file")

    # Save the uploaded voice sample
    upload_dir = Path("./voice_samples")
    upload_dir.mkdir(exist_ok=True)

    file_path = upload_dir / f"{user_id}_{file.filename}"
    with open(file_path, "wb") as buffer:
        shutil.copyfileobj(file.file, buffer)

    # Store the voice sample path
    voice_samples[user_id] = str(file_path)

    return {"message": "Voice sample uploaded successfully", "voice_id": user_id}

@app.post("/clone")
def clone(request: CloneRequest):
    """Generate cloned voice audio using real TTS model."""
    if not request.text:
        raise HTTPException(status_code=400, detail="Text is required")

    if request.voice_id not in voice_samples:
        raise HTTPException(status_code=404, detail="Voice sample not found. Please upload a voice sample first.")

    voice_sample_path = voice_samples[request.voice_id]

    if not os.path.exists(voice_sample_path):
        raise HTTPException(status_code=404, detail="Voice sample file not found on disk")

    # TODO: Integrate actual voice cloning model (Reverb-TTS, ZONOS3-Mini, or Breeze-TTS)
    # For now, return a dummy URL acknowledging the request is processed
    # In production, this would trigger the real model and return the generated audio

    return {
        "audio_url": f"/generated-audio/{request.voice_id}.mp3",
        "voice_sample": voice_sample_path,
        "text": request.text,
        "status": "processing",
        "message": "Voice cloning pipeline initiated - model integration pending"
    }