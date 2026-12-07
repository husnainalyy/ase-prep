# Day 10 — OS

**Topic:** Threads and Multithreading

---

## 1. What is a thread?

### Answer

A thread is one line of execution inside a process. The process can contain several threads, and they share that process's memory.

- Every thread has its own stack, its own registers, and its own program counter. That is how two threads can be inside different functions at the same time.
- The threads share the code, the global data, the heap, and the open files. They also share the process id.
- The operating system schedules threads. On more than one core, two threads of the same process can run at the same moment.
- Creating a thread is cheaper than creating a process, because the new thread does not need a new address space.
- Shared memory means one thread can read what another thread wrote. When both change the same variable, the program uses a lock so the updates do not collide.

### Interview

A thread is a single path of execution inside a process. It has its own stack and program counter, and it shares the process's code, heap, and open files with the other threads. Threads are cheaper to create than processes. Shared data needs a lock when more than one thread writes it.

#### Example

Ali's browser is one process. One thread draws the page, one thread downloads a file, and one thread plays a video. All three can read the same cookies. Each has its own stack for the function it is running. The download thread can keep reading the network while the drawing thread updates the window.

---

## 2. What are the advantages of multithreading?

### Answer

Multithreading lets one program do several pieces of work at the same time and stay responsive while one piece waits.

- A slow task, such as a download or a disk read, can run on one thread. The thread that handles the screen keeps running, so the window still answers clicks.
- On several cores the threads run truly in parallel, so a big calculation finishes sooner when it can be split.
- Threads share memory directly. Passing the data through the kernel, the way two processes must, is unnecessary.
- Creating and switching a thread costs less than creating and switching a process, because the address space stays the same.
- The cost is coordination. Shared data needs locks, and a mistake in one thread can corrupt data the other threads use.

### Interview

Multithreading keeps the program responsive, uses more than one core, and shares memory without a new process. A download can run beside the user interface. The tradeoff is that shared data must be protected, because the threads see the same heap.

#### Example

Ali exports a long video. One thread encodes the frames. Another thread moves the progress bar and still accepts the Cancel click. With a single thread the window would freeze until the export finished. The encoder and the window share the same project data in memory.
