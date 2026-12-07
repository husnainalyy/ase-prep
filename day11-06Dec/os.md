# Day 11 — OS

**Topic:** Threads and Multithreading

---

## 1. Difference between single-threading and multithreading.

### Answer

A single-threaded process has one line of execution. A multithreaded process has several, and they share the process memory.

- The single thread has one program counter and one stack. The next instruction is always that thread's next instruction.
- A blocking call, such as reading a file, stops the whole program. The window cannot update until the call returns.
- Multithreading gives each task its own stack and program counter. One thread can wait on the disk while another handles clicks.
- The threads still belong to one process, so they share the heap and the open files.
- Several cores can run several of those threads at once. A single thread can be on only one core at a time.
- Single-threaded code has no lock to get wrong. Multithreaded code must protect data that more than one thread writes.

### Interview

Single-threading is one path through the program, so a wait freezes everything else. Multithreading is several paths in one process, each with its own stack, sharing the heap. The interface can stay alive during a download, and more than one core can be used. Shared writes need a lock.

#### Example

Ali's photo exporter is single-threaded, so the window freezes until every photo is written. The same program with two threads encodes on one thread and keeps drawing the window on the other. Cancel still works during the export because the window thread is not the one waiting on the disk.

---

## 2. Difference between user-level and kernel-level threads.

### Answer

User-level threads are created and switched by a library inside the process. Kernel-level threads are created and scheduled by the operating system.

- The kernel sees a process that uses only user-level threads as one schedulable unit. Switching those threads does not enter the kernel, so the switch is fast.
- If one user-level thread blocks in a system call, the kernel blocks the whole process. The other user-level threads stop too.
- The kernel does not place two user-level threads of that process on two cores, because it knows about only one unit.
- A kernel-level thread is visible to the scheduler. Each one can run on its own core, and one thread blocking on disk leaves the others running.
- Creating and switching a kernel thread costs a system call. That cost is higher than a user-level switch.
- Many systems map several user-level threads onto a smaller set of kernel threads. The library schedules inside the process, and the kernel schedules the kernel threads across cores.

### Interview

User-level threads are scheduled by a library, switch quickly, and are invisible to the kernel, so one blocking call stalls all of them and they share one core. Kernel-level threads are scheduled by the operating system, can run on several cores, and a blocked thread does not stop the others. The kernel switch costs more because it enters the kernel.

#### Example

A library inside Ali's video editor switches three user-level threads on one kernel thread. The switch is cheap, but when one thread reads a huge file the whole editor pauses. If those three are kernel threads, the file read blocks only that thread. The preview thread keeps running, and the scheduler can put the encoder and the preview on two cores.
