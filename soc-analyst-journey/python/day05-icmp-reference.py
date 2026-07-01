# icmp_types.py
# ICMP Type Reference — Day 5 Lab

type_0 = "Echo Reply — response to a ping"
type_3 = "Destination Unreachable — host/port/network not reachable"
type_8 = "Echo Request — what ping sends"
type_11 = "Time Exceeded — TTL hit zero, used by traceroute"

print("=== ICMP TYPE REFERENCE ===")
print("Type 0:", type_0)
print("Type 3:", type_3)
print("Type 8:", type_8)
print("Type 11:", type_11)

# What is the detection threshold for payload anomaly?
normal_payload_bytes = 48
suspicious_threshold_bytes = 256
print("\nNormal ICMP payload:", normal_payload_bytes, "bytes")
print("Suspicious threshold:", suspicious_threshold_bytes, "bytes")
