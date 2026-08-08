from metrics import (
    accuracy_score,
    coherence_score,
    perplexity_score
)


def evaluate(reference, generated):

    accuracy = accuracy_score(
        reference,
        generated
    )

    coherence = coherence_score(
        generated
    )

    perplexity = perplexity_score(
        generated
    )

    overall = round(

        (
            accuracy +
            coherence +
            (100 - perplexity)

        ) / 3,

        2

    )

    return {

        "accuracy": accuracy,

        "coherence": coherence,

        "perplexity": perplexity,

        "overall": overall

    }