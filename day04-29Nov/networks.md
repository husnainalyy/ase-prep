# Day 4 — Computer Networks

**Topic:** Networking Fundamentals

---

## 1. Difference between a public IP and a private IP.

### Answer

A public IP is reachable on the Internet. A private IP is used only inside a local network.

- A public IP is assigned by an ISP and is unique on the Internet. Websites and the outside face of a home router use public IPs, so the rest of the world can send them data.
- A private IP is used inside a home, school, or office. The same private address can exist in many separate networks, because those networks are not addressed directly from the Internet.
- The private IPv4 ranges are `10.0.0.0` to `10.255.255.255`, `172.16.0.0` to `172.31.255.255`, and `192.168.0.0` to `192.168.255.255`.
- `192.168.1.10` is private. `8.8.8.8` is public.
- A home router has a public IP on the Internet side and hands out private IPs to the phone and the laptop.
- NAT, Network Address Translation, lets those private devices share the one public IP. The router rewrites the address as traffic leaves and as the replies come back.

### Interview

A public IP is globally unique and reachable on the Internet. It is assigned by the ISP. A private IP is used only inside a local network, and the same address can be reused in another home or office. The private ranges are 10.0.0.0/8, 172.16.0.0 to 172.31.255.255, and 192.168.0.0/16. A home router has one public IP and gives private IPs to the devices inside. NAT lets those devices share the public IP.

#### Example

Ali's phone is `192.168.1.20` and the laptop is `192.168.1.10`. Both are private. The home router's address on the Internet is `203.0.113.8`, which is public. When the phone opens a website, the router sends the request out as `203.0.113.8` and brings the reply back to `192.168.1.20`. The website never sees the private address.
