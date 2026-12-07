# Day 11 — Computer Networks

**Topic:** IP Addressing and Subnetting

---

## 1. What is a subnet mask?

### Answer

A subnet mask says which bits of an IP address name the network and which bits name the host.

- The mask is 32 bits, written like an address. `255.255.255.0` means the first 24 bits are the network and the last 8 bits are the host.
- A bitwise AND of the address and the mask produces the network address. Host bits in that result are zero.
- The broadcast address of the subnet is the same network with every host bit set to 1. Packets sent there are meant for every host on that subnet.
- Usable host addresses are the numbers between the network address and the broadcast address.
- Two machines with the same network address, after the mask is applied, are on the same subnet and can be reached locally. A different network address means the packet goes to a router.
- The mask must be a run of 1-bits followed by a run of 0-bits. `255.255.255.0` is valid. A mask with 1-bits after 0-bits is not.

### Interview

A subnet mask splits an IP address into a network part and a host part. `255.255.255.0` keeps 24 network bits. ANDing the address with the mask gives the network address, and the host bits all set to 1 give the broadcast address. Hosts that produce the same network address are on the same subnet. Everyone else is reached through a router.

#### Example

Ali's laptop is `192.168.1.10` with mask `255.255.255.0`. The network address is `192.168.1.0`. The broadcast address is `192.168.1.255`. Usable hosts run from `.1` through `.254`, so his phone at `192.168.1.20` is local. `192.168.2.20` has a different network address, so a packet to it goes to the router.

---

## 2. What is CIDR notation?

### Answer

CIDR writes the mask as a slash and the count of network bits. CIDR stands for Classless Inter-Domain Routing.

- `192.168.1.10/24` means the first 24 bits are the network. That is the same mask as `255.255.255.0`.
- `/16` is `255.255.0.0`. `/8` is `255.0.0.0`. The number after the slash can be any length from 0 to 32, so a network is no longer stuck on the old class sizes.
- A shorter prefix is a larger network. `/16` has 16 host bits and far more addresses than `/24`, which has 8 host bits.
- The number of addresses in the block is 2 raised to the number of host bits. The host bits are `32` minus the prefix. `/24` has 256 addresses, including the network address and the broadcast address.
- Routers advertise these prefixes. A longer, more specific prefix wins when two routes both match a destination.
- CIDR replaced classful addressing, where the mask was implied by the address class. The class letters are still useful history. The prefix length is what a modern route uses.

### Interview

CIDR writes a mask as `/n`, where n is the number of leading network bits. `/24` is `255.255.255.0`. The host count is 2 to the power of `32 - n`, so `/24` holds 256 addresses. A smaller prefix number is a bigger block. Routing uses the longest matching prefix. This is the classless replacement for fixed class A, B, and C masks.

#### Example

`10.0.0.0/8` is the whole private class A block, about 16 million addresses. Ali's home uses `192.168.1.0/24`, which is 256 addresses inside the private class C range. His laptop `192.168.1.10/24` belongs to that `/24`. A route for `192.168.0.0/16` and a route for `192.168.1.0/24` both match him, and the router chooses `/24` because 24 is the longer prefix.
