from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="AURA AI API")

class ChatRequest(BaseModel):
    message: str
    model: str = "auto"

@app.get("/health")
def health():
    return {"status": "ok", "service": "aura-api"}

@app.post("/chat")
def chat(body: ChatRequest):
    # Safe scaffold: provider integration will be added server-side.
    return {
        "reply": "Сервер AURA доступен. Подключение AI-провайдера ещё не настроено.",
        "selected_model": body.model
    }
