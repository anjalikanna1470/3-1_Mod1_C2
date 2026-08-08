import requests
from config import GROQ_API_KEY, MODEL_NAME

API_URL = "https://api.groq.com/openai/v1/chat/completions"

def generate_text(prompt: str):

    headers = {
        "Authorization": f"Bearer {GROQ_API_KEY}",
        "Content-Type": "application/json"
    }

    payload = {
        "model": MODEL_NAME,
        "messages": [
            {
                "role": "user",
                "content": prompt
            }
        ],
        "temperature": 0.7
    }

    response = requests.post(
        API_URL,
        headers=headers,
        json=payload,
        timeout=60
    )

    print("Status:", response.status_code)
    print(response.text)

    response.raise_for_status()

    data = response.json()

    return data["choices"][0]["message"]["content"]