# Day 10 — Computer Networks

**Topic:** IP Addressing and Subnetting

---

## 1. Difference between IPv4 and IPv6.

### Answer

Both versions identify a machine and let routers forward packets. The address size and the header are different.

- IPv4 addresses are 32 bits, written as four decimal numbers, such as `192.168.1.10`. The space is about 4.3 billion addresses.
- IPv6 addresses are 128 bits, written as hexadecimal groups separated by colons, such as `2001:db8::10`. The space is large enough for a public address per device.
- IPv4 relies on private ranges and NAT so many devices can share one public address. IPv6 was introduced so that sharing would no longer be required by a shortage.
- The IPv6 header is simpler. Routers do less work per packet, and extra options travel in extension headers.
- IPv4 has broadcast. IPv6 uses multicast to reach a group and has no broadcast.
- A packet of one version is not understood as the other. Hosts often run both at once, which is called dual stack.

### Interview

IPv4 is a 32-bit dotted address. IPv6 is a 128-bit hexadecimal address, introduced because the IPv4 space ran out. IPv6 has a simpler header and no broadcast. NAT is the IPv4 way to share a public address. The two versions do not speak to each other directly, so a laptop often keeps both.

#### Example

Ali's laptop is `192.168.1.10` on IPv4 and `2001:db8::10` on IPv6. A site that publishes an IPv6 address is reached with the IPv6 packet. A site that has only an IPv4 address is reached with the IPv4 packet. The same browser uses whichever address the site offers.

---

## 2. What are the different IPv4 address classes?

### Answer

Classful addressing split the IPv4 space by the first bits of the address. CIDR replaced it in practice. Interviews still ask for the five classes.

- **Class A:** `0.0.0.0` to `127.255.255.255`. The first bit is 0. The first number is the network, so the default mask is `/8`. `127.0.0.1` is the loopback address of this class.
- **Class B:** `128.0.0.0` to `191.255.255.255`. The first two bits are 10. The default mask is `/16`.
- **Class C:** `192.0.0.0` to `223.255.255.255`. The first three bits are 110. The default mask is `/24`. A typical home network such as `192.168.1.0` sits in this range and is private.
- **Class D:** `224.0.0.0` to `239.255.255.255`. These are multicast addresses, used to reach a group rather than one host.
- **Class E:** `240.0.0.0` to `255.255.255.255`. This block is reserved for experiments and future use.
- Private addresses inside A, B, and C are `10.0.0.0/8`, `172.16.0.0/12`, and `192.168.0.0/16`. They are not routed on the public Internet.

### Interview

Class A runs from 0 to 127 with a `/8` mask, class B from 128 to 191 with a `/16`, and class C from 192 to 223 with a `/24`. Class D, 224 to 239, is multicast. Class E, 240 to 255, is reserved. `127.0.0.1` is loopback. Modern networks use CIDR instead of these fixed class masks, but the class ranges are still the vocabulary for reading an old address.

#### Example

`10.1.2.3` begins with 10, so it is a class A private address. `172.16.5.4` begins in 128 to 191, so it is class B, and this particular value is also private. `192.168.1.10` is class C and private. `224.0.0.1` is class D, a multicast group, so it is not assigned to one laptop.
