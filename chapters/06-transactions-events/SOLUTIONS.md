# Solution Notes

Keep local atomic database work in one service transaction. Use after-commit listeners for local post-commit behavior when loss on process crash is acceptable. Use an outbox plus publisher for durable integration events.
