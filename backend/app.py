from flask import Flask, request, jsonify
from flask_cors import CORS

from models.groq_client import generate_text
from evaluator import evaluate

app = Flask(__name__)

CORS(app)


@app.route("/health")

def health():

    return jsonify({

        "status": "running"

    })


@app.route("/generate", methods=["POST"])

def generate():

    data = request.get_json()

    prompt = data["prompt"]

    generated = generate_text(prompt)

    scores = evaluate(
        prompt,
        generated
    )

    return jsonify({

        "prompt": prompt,

        "generated_text": generated,

        "accuracy": scores["accuracy"],

        "coherence": scores["coherence"],

        "perplexity": scores["perplexity"],

        "overall": scores["overall"]

    })


if __name__ == "__main__":

    app.run(
        host="0.0.0.0",
        port=5000,
        debug=True
    )