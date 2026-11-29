# Day 4 — OS

**Topic:** Fundamentals

---

## 1. Difference between user mode and kernel mode.

### Answer

User mode is the restricted mode where applications run. Kernel mode is the privileged mode where the operating system kernel runs.

- In user mode a program can use its own memory. It cannot touch the disk, the network, or another program's memory on its own.
- In kernel mode the code can use any memory and any device. The kernel runs in this mode.
- A program asks for a privileged job with a system call. The CPU switches to kernel mode, the kernel does the job, and the CPU switches back to user mode.
- An interrupt, such as a key press or a finished disk read, also enters kernel mode.
- A crash in user mode stops that one program. A crash in kernel mode can stop the whole computer, because the kernel was running with full privilege.
- On a typical processor, user mode is ring 3 and kernel mode is ring 0. Ring 0 is the higher privilege.

### Interview

User mode is where applications run, with access limited to their own memory. Kernel mode is where the kernel runs, with full access to memory and hardware. A system call or an interrupt switches the CPU into kernel mode for one job, then it returns to user mode. A fault in user mode stops the application. A fault in kernel mode can bring down the system. User mode is ring 3, and kernel mode is ring 0.

#### Example

A text editor runs in user mode. When you save a file, it makes a system call. The CPU enters kernel mode, the kernel writes the bytes to the disk, and the editor continues in user mode. The editor never commands the disk while it is in user mode. If the editor crashes, the kernel keeps running and the other programs stay open.
