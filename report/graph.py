import pandas as pd
import matplotlib.pyplot as plt
import os
"""
{Alireza} Navid & Hellali - Sadra Moosavi
"""

def plot_performance():
    current_dir = os.path.dirname(os.path.abspath(__file__))
    
    csv_path = os.path.join(current_dir, 'results.csv')
    output_image_path = os.path.join(current_dir, 'execution_time_chart.png')
    try:
        df = pd.read_csv(csv_path)
    except Exception as e:
        print(f"Error: '{csv_path}' not found. Please run Test.java first!")
        return

    plt.figure(figsize=(10, 6))
    algorithms = {
        'DP': {'label': 'Dynamic Programming', 'color': 'blue', 'marker': 'o'},
        'BT': {'label': 'Backtracking', 'color': 'red', 'marker': 's'},
        'BNB': {'label': 'Branch & Bound', 'color': 'green', 'marker': '^'},
        'Greedy': {'label': 'Greedy (Approx)', 'color': 'orange', 'marker': 'd'}
    }
    
    for algo, style in algorithms.items():
        valid_data = df[df[algo] >= 0]
        
        plt.plot(valid_data['Size'], valid_data[algo], 
                 label=style['label'], 
                 color=style['color'], 
                 marker=style['marker'], 
                 linewidth=2, markersize=7)

    plt.xlabel('Input Size (Number of Items)', fontsize=12, fontweight='bold')
    plt.ylabel('Execution Time (ms) - Log Scale', fontsize=12, fontweight='bold')
    plt.title('Knapsack 2D: Execution Time vs Input Size', fontsize=14, fontweight='bold', pad=15)
    
    plt.yscale('log')
    plt.grid(True, which="both", ls="--", alpha=0.5)
    plt.legend(fontsize=11, loc='upper left')

    plt.tight_layout()
    
    plt.savefig(output_image_path, dpi=300)
    print(f"Success! Chart successfully generated and saved as '{output_image_path}'")
    plt.show()

if __name__ == "__main__":
    plot_performance()