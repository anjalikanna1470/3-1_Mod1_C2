from difflib import SequenceMatcher


def accuracy_score(reference, generated):

    score = SequenceMatcher(
        None,
        reference.lower(),
        generated.lower()
    ).ratio()

    return round(score * 100, 2)


def coherence_score(generated):

    words = generated.split()

    if len(words) < 10:
        return 60.0

    elif len(words) < 30:
        return 75.0

    elif len(words) < 60:
        return 88.0

    else:
        return 95.0


def perplexity_score(generated):

    words = generated.split()

    score = max(
        5,
        100 - len(words)
    )

    return round(score,2)