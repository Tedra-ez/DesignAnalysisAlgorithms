import pandas as pd
import matplotlib.pyplot as plt

# Загружаем CSV с результатами (собрать через Main.java)
df = pd.read_csv("results.csv")

# Time vs n
plt.figure()
for algo in df["Algorithm"].unique():
    sub = df[df["Algorithm"] == algo]
    plt.plot(sub["n"], sub["timeNs"], marker="o", label=algo)
plt.xlabel("n")
plt.ylabel("Time (ns)")
plt.title("Time vs n")
plt.legend()
plt.grid(True)
plt.show()

# Depth vs n
plt.figure()
for algo in df["Algorithm"].unique():
    sub = df[df["Algorithm"] == algo]
    plt.plot(sub["n"], sub["maxDepth"], marker="o", label=algo)
plt.xlabel("n")
plt.ylabel("Max Depth")
plt.title("Recursion Depth vs n")
plt.legend()
plt.grid(True)
plt.show()