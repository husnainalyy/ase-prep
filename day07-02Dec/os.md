# Day 7 — OS

**Topic:** Processes

---

## 1. Difference between a program and a process.

### Answer

A program is a file of instructions stored on disk. A process is that program after the operating system has started it.

- The program is passive. It has no process id, no state, and no turn on the CPU. Chrome sitting in the Applications folder is a program.
- The process is active. It has a process id, its own memory, a state such as ready or running, and a process control block.
- Its memory holds the code, the global data, the stack, and the heap. The file on disk does not have those.
- One program can be started many times. Each start is a separate process, with its own id and its own memory.
- When Ali quits Chrome, that process ends. The program file remains on the disk and can be started again.

### Interview

A program is the executable file stored on disk. A process is a program in execution. The process has a process id, its own memory, a state, and a process control block. The program has none of those. Starting the same program twice creates two processes. Ending a process leaves the program file where it was.

#### Example

Chrome installed on Ali's laptop is a program. When he opens it, the operating system creates a process, gives it a process id such as 4412, loads the code into memory, and schedules it. Opening Chrome again creates a second process with a different id. Closing one window ends that process. The Chrome file is still on the disk.

---

## 2. What is process scheduling?

### Answer

Process scheduling is the operating system choosing which ready process gets the CPU, and for how long.

- Ready processes wait in the ready queue. The short-term scheduler, also called the CPU scheduler, picks the next one.
- A context switch saves the running process into its process control block and loads the next process from its own block.
- Preemptive scheduling can take the CPU away, usually when a time slice ends. Round robin works this way.
- Non-preemptive scheduling leaves the process on the CPU until it finishes or blocks for input or output. First come, first served works this way.
- The long-term scheduler decides which new jobs are admitted into memory. The medium-term scheduler swaps a process out to disk and back when memory is tight.
- Common CPU algorithms are first come first served, shortest job first, round robin, and priority. First come first served runs the oldest ready process. Shortest job first runs the process with the smallest next CPU burst. Round robin gives each process a time slice, then moves it to the back of the queue. Priority runs the ready process with the highest priority.
- The goals are a busy CPU, a short wait for interactive programs, and a fair share of time.

### Interview

Process scheduling decides which ready process runs on the CPU and for how long. The CPU scheduler picks from the ready queue, and a context switch saves one process control block and loads the next. Preemptive scheduling can interrupt a running process when its time slice ends. Non-preemptive scheduling waits until the process finishes or blocks. The common algorithms are first come first served, shortest job first, round robin, and priority.

#### Example

Ali's laptop is running Chrome, a music player, and a download on one CPU. Only one of them executes at a time. The scheduler runs Chrome for a short slice, saves Chrome's registers into its process control block, and loads the music player. The music player gets the next slice, then the download. Ali hears the music and sees the page together because the switches are fast. When Chrome asks for a file from disk, it leaves the CPU and waits, and the scheduler runs one of the others.
