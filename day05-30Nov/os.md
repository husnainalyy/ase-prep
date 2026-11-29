# Day 5 — OS

**Topic:** Processes

---

## 1. What is a process?

### Answer

A process is a program that is running. The file on disk is the program. The process is that program after the operating system has started it.

- The operating system gives the process a process id, its own memory, and a turn on the CPU.
- Its memory holds the code, the global data, the stack for function calls, and the heap for memory requested at run time.
- The operating system keeps a process control block for it. That record stores the id, the state, the register values, and the list of open files.
- One program can be started more than once. Each start is its own process, with its own id and its own memory.
- A process does not touch another process's memory. They ask the kernel when they need to share something.

### Interview

A process is a program in execution. The program is the file stored on disk, and the process is that program running, with a process id, its own memory, and CPU time. The operating system tracks it in a process control block. Starting the same program twice creates two processes.

#### Example

Chrome installed on the disk is a program. When Ali opens it, the operating system creates a process, gives it a process id such as 4412, loads the code into memory, and schedules it. Opening Chrome again creates a second process with a different id. Closing a window ends that process. The program file stays on the disk.

---

## 2. What are the different states of a process?

### Answer

A process moves through a small set of states from the moment it is created until it finishes. Five states cover the interview answer.

- **New:** the process is being created. The operating system is still setting up its process control block and memory.
- **Ready:** the process has everything it needs and is waiting for a turn on the CPU.
- **Running:** the process is on the CPU, executing its instructions. On one CPU, one process runs at a time.
- **Waiting:** the process cannot continue until something happens, usually input or output. It leaves the CPU. This state is also called blocked.
- **Terminated:** the process has finished or been stopped. The operating system frees its memory.
- A common path is New, then Ready, then Running, then Terminated. If the time slice ends, Running goes back to Ready. If the process asks for a file or a key press, Running goes to Waiting, and Waiting returns to Ready when the event arrives.

### Interview

The five states are new, ready, running, waiting, and terminated. New means the process is being created. Ready means it is waiting for the CPU. Running means it is on the CPU. Waiting, or blocked, means it is paused for something such as disk or keyboard input. Terminated means it is finished. When its time slice ends it goes from running back to ready. When it waits for input or output it goes from running to waiting, then back to ready.

#### Example

A process is ready, then the scheduler runs it. It asks to read a file, so it moves to waiting and another process runs. The disk finishes, so the first process becomes ready again. The scheduler runs it once more, `main` returns, and the process is terminated.
