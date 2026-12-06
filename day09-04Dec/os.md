# Day 9 — OS

**Topic:** Processes

---

## 1. Difference between a process and a thread.

### Answer

A process is a running program with its own memory. A thread is a single line of execution inside a process. One process can hold several threads.

- The process owns the address space: the code, the global data, and the heap. Threads in that process share all three.
- Each thread has its own stack, its own registers, and its own program counter. That is what lets two threads run different functions at the same time.
- Threads also share the open files and the process id. The operating system still schedules each thread.
- Creating a thread and switching to it is cheaper than creating a process, because the memory mapping stays the same.
- A bug that writes over shared memory can disturb every thread in the process. Two processes do not share that memory, so one process's write stays inside itself.
- Threads cooperate with locks when they change the same data. Processes share data by asking the kernel.

### Interview

A process has its own memory and its own process id. A thread is one path of execution inside that process, with its own stack and program counter, while it shares the code, the heap, and the open files with the other threads. Thread creation and a thread switch are cheaper. Shared memory means one thread's mistake can affect the others, so shared data needs a lock.

#### Example

Ali's browser is one process. One thread runs the page, another downloads a file, and another plays a video. All three see the same cookies and the same heap. Each has its own stack for its function calls. Opening a second browser window as a separate process gives that window its own memory. Closing the first process does not free the second one's memory.

---

## 2. What are parent and child processes?

### Answer

A parent process is the process that creates another process. The new one is the child.

- On Unix the child is created with `fork`. The child is a copy of the parent at that moment, and then it can replace its program with `exec`.
- The child receives its own process id. Its parent process id, the PPID, is the parent's PID.
- The child gets its own address space. A later write in the child does not change the parent's variables.
- The parent can wait for the child to finish and can read the child's exit status. If the parent exits first, the child is reparented, usually to PID 1.
- A child that finishes before the parent collects that status is a zombie until the parent waits. A parent that exits and leaves children behind makes those children orphans, and PID 1 adopts them.
- The first process, PID 1, is the ancestor of the other processes on the system.

### Interview

The parent creates the child. The child has its own PID, and its PPID is the parent's PID. After `fork` the child is a copy, with separate memory, and `exec` can make it run a different program. The parent can wait for the exit status. A finished child that has not been waited for is a zombie. A child whose parent has already exited is adopted by PID 1.

#### Example

Ali's shell is PID 220. He types a command to open a calculator. The shell forks, and the child is PID 221 with PPID 220. The child then runs the calculator program. The shell waits. When Ali quits the calculator, PID 221 ends and the shell learns that it finished. The shell is still PID 220.
