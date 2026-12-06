# Day 8 — OS

**Topic:** Processes

---

## 1. What is a context switch?

### Answer

A context switch is the operating system pausing one process and resuming another on the CPU.

- The running process has its state in the CPU registers and the program counter. That state is its context.
- The switch saves that state into the process control block, then loads the next process's saved state from its own block.
- After the switch, the CPU is executing the second process. The first one is ready or waiting, and it continues later from the saved instruction.
- Switches happen when the time slice ends, when the process waits for disk or a key press, when a higher-priority process becomes ready, or when the process ends.
- The switch itself does no work for the user. That cost is overhead, so very frequent switches make the machine feel slower.

### Interview

A context switch saves the running process and restores another so the CPU can run the next one. The saved data is the program counter, the registers, and the rest of the process control block. It happens on a timer interrupt, a wait for input or output, or when a higher-priority process is ready. The process that was paused continues later from the same instruction.

#### Example

Ali's browser is running, and the music player is ready. The time slice ends. The operating system writes the browser's program counter and registers into the browser's process control block, marks the browser ready, and loads the music player's saved registers. The music player runs. On a later switch those browser registers are loaded again, and the browser continues from the instruction it was about to run.

---

## 2. What happens during a context switch?

### Answer

The switch is a fixed sequence. The kernel runs it. The process does not.

- An interrupt or a system call enters the kernel. The CPU is no longer running the process's own code.
- The kernel saves the process's program counter, registers, and stack pointer into its process control block, and it records the new state, usually ready or waiting.
- The scheduler picks the next process from the ready queue.
- The kernel loads that process's registers and program counter from its process control block, and it switches the memory mapping so the CPU sees that process's address space.
- The CPU then resumes at the restored program counter. The newly running process does not know it was paused.
- The kernel may also flush address-translation entries that belonged to the old process, which is part of why a process switch costs more than a thread switch inside one process.

### Interview

During a context switch the kernel saves the current process into its process control block, chooses the next ready process, and loads that process's registers, program counter, and memory mapping. The old process is marked ready or waiting. Execution continues at the new process's saved instruction. The work is done by the kernel, and the time it takes is overhead.

#### Example

Chrome is running and then asks to read a file. The kernel saves Chrome's registers, marks Chrome waiting, and selects the music player from the ready queue. It loads the music player's registers and points the CPU at the music player's memory. The music player runs while the disk works. When the disk finishes, Chrome becomes ready, and a later switch restores Chrome's saved registers so the read can finish.
