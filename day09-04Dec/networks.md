# Day 9 — Computer Networks

**Topic:** IP Addressing and Subnetting

---

## 1. What is IPv4?

### Answer

IPv4 is Internet Protocol version 4. It is the addressing scheme most networks still use to deliver packets.

- An IPv4 address is 32 bits, written as four numbers from 0 to 255 separated by dots. `192.168.1.10` is one address.
- 32 bits give about 4.3 billion addresses. That space is too small for every phone, server, and sensor on the Internet.
- A public address is reachable on the Internet and must be unique there. A private address is reused inside each home or office. NAT lets those private machines share one public address.
- The private ranges are `10.0.0.0/8`, `172.16.0.0` through `172.31.255.255`, and `192.168.0.0/16`.
- The address sits in the IP header. Routers forward the packet by that destination address. This is OSI layer 3, the TCP/IP Internet layer.
- A subnet mask says which bits name the network and which bits name the host. `255.255.255.0`, also written `/24`, leaves the last number as the host.

### Interview

IPv4 uses a 32-bit address, written as four dotted numbers such as `192.168.1.10`. Routers forward packets with it at the Internet layer. The public space is about 4.3 billion addresses, so homes use private ranges and NAT. A subnet mask, such as `/24`, splits the address into a network part and a host part.

#### Example

Ali's laptop is `192.168.1.10` with mask `255.255.255.0`. The network is `192.168.1.0`, and `.10` is the host. His phone, `192.168.1.20`, is on the same subnet, so the switch can deliver frames locally. A website at `93.184.216.34` is on another network, so the laptop sends that packet to the router.

---

## 2. What is IPv6, and why was it introduced?

### Answer

IPv6 is Internet Protocol version 6. It was introduced because the IPv4 address space was running out.

- An IPv6 address is 128 bits. The space is large enough that every device can have a unique public address.
- It is written as eight groups of hexadecimal separated by colons. A run of zeros can be compressed with `::`, once in an address. `2001:db8::1` is one address.
- The header is simpler than IPv4. Routers do less per-packet work, and options are moved into extension headers.
- IPv6 has no broadcast. Neighbors are found with multicast. Address configuration can happen automatically.
- NAT was the IPv4 response to the shortage. IPv6's size removes that reason for hiding many machines behind one public address.
- The two versions do not speak to each other directly. A network runs both during the change, which is dual stack, or it translates at a gateway.

### Interview

IPv6 uses 128-bit addresses, written in hexadecimal with colons, because 32-bit IPv4 could not give a public address to every device. The header is simpler, there is no broadcast, and the address space is large enough that NAT is no longer required for shortage. IPv4 and IPv6 do not interoperate by themselves, so hosts often run both.

#### Example

Ali's laptop has a private IPv4 address, `192.168.1.10`, and an IPv6 address, `2001:db8::10`. The website he opens has an IPv6 address too, so the laptop sends an IPv6 packet with that destination and no NAT rewrite. A site that has only IPv4 is reached with the IPv4 address instead. The laptop keeps both stacks so either kind of server answers.
