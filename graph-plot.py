import matplotlib.pyplot as plt
import numpy as np

n_values = [
    1000, 5000, 10000, 15000, 20000, 25000,
    30000, 35000, 40000, 45000, 55000, 65000,
    75000, 85000, 95000, 105000, 115000, 125000
]

time_microseconds = [
    12601, 21711, 38081, 66586, 115962, 193456,
    265861, 353685, 462390, 581957, 914349, 1213651,
    1626427, 2101201, 2805892, 3301488, 4059190, 4601380
]
time_milliseconds = [t / 1000.0 for t in time_microseconds]

n_arr = np.array(n_values, dtype=np.float64)
time_arr = np.array(time_milliseconds, dtype=np.float64)

t_theo_raw = n_arr**2
k_values = time_arr / t_theo_raw
k_avg = np.mean(k_values)

print(f"Calculated Average Scaling Constant (K_avg): {k_avg:.12f}")
print("(This K_avg is the average of T_exp / n^2 for each data point)")

n_smooth = np.linspace(min(n_arr), max(n_arr), 500)
t_theo_raw_smooth = n_smooth**2
time_theoretical_scaled = k_avg * t_theo_raw_smooth

fig, ax = plt.subplots()
ax.plot(n_arr, time_arr, 'o-', label='Practical (Actual Time)', color='red', zorder=5)
ax.plot(n_smooth, time_theoretical_scaled, label=f'Scaled Theoretical $O(n^2)$ (K * n^2)', color='blue', linestyle='--')
ax.set_xlabel('n (Number of Floors)')
ax.set_ylabel('Time (milliseconds)')
ax.set_title('Practical vs. Theoretical for \'Magical eggs and tiny floors\' -- DP problem')
ax.legend()
ax.grid(True, linestyle=':', alpha=0.6)

plt.show()
