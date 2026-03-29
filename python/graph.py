import pandas as pd
import matplotlib.pyplot as plt

# Read CSV file
data = pd.read_csv("../data/results.csv")

# Plot graph
for algo in data['Algorithm'].unique():
    subset = data[data['Algorithm'] == algo]
    plt.plot(subset['Size'], subset['Time'], marker='o', label=algo)

plt.xlabel("Input Size")
plt.ylabel("Time (ms)")
plt.title("Sorting Algorithm Comparison")
plt.legend()
plt.grid()

plt.show()