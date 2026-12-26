# TransferQueue Interface and LinkedTransferQueue

## What is TransferQueue?

`TransferQueue<E>` extends `BlockingQueue<E>` and adds operations that let a producer wait until a consumer actually receives an element. It supports both normal queue insertion and direct transfer.

## Why Do We Need TransferQueue?

A normal `put()` waits for queue capacity when bounded. A transfer operation can wait specifically for a consumer to receive the item, which is useful when handoff confirmation matters.

## Main Characteristics

- Extends `BlockingQueue`.
- Supports regular Queue and BlockingQueue operations.
- Adds `transfer()` and `tryTransfer()` methods.
- `transfer(e)` waits until a consumer takes the element.
- `tryTransfer(e)` transfers immediately only if a consumer is waiting.
- `LinkedTransferQueue` is the standard implementation.
- LinkedTransferQueue is unbounded and does not allow null elements.

## Important Methods

| Method | Behavior |
|--------|----------|
| `transfer(e)` | Waits until a consumer receives the element |
| `tryTransfer(e)` | Transfers only if a consumer is waiting now |
| `tryTransfer(e, time, unit)` | Waits up to the given time for a consumer |
| `hasWaitingConsumer()` | Checks whether a consumer is waiting |
| `getWaitingConsumerCount()` | Returns an estimate of waiting consumers |

## When to Use?

Use TransferQueue when direct producer-to-consumer handoff is an important requirement. For ordinary producer-consumer buffering, a simpler BlockingQueue is usually sufficient.
