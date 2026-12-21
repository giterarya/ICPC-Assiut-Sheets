<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/U">U. Knapsack</a></h2>
<h3>Sheet #7 (Recursion) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 2 seconds &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>There are $$$N$$$ items numbered from <span class="tex-font-style-bf">1</span> to $$$N$$$. The $$$i_{th}$$$ item has a weight of $$$w_i$$$ and a value of $$$v_i$$$.</p><p>You have to choose some items out of the $$$N$$$ items and carry them home in a knapsack. The capacity of the knapsack is $$$W$$$ which donate the <span class="tex-font-style-bf">maximum</span> weight that can be carried inside the knapsack. In other words, $$$W$$$ means the total summation of all weights of items that can be carried in the knapsack.</p><p>Print <span class="tex-font-style-bf">maximum</span> possible sum of values of items that you can take home.</p><p><span class="tex-font-style-bf">Note:</span> Solve this problem using recursion.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains two numbers $$$N$$$ and $$$W$$$ $$$(1 \leq N \leq 20, 1 \leq W \leq 100)$$$ number of items and the capacity of the knapsack.</p><p>Next $$$N$$$ lines will contain two numbers $$$w_i$$$ and $$$v_i$$$ $$$(1 \leq w_i \leq 50, 1 \leq v_i \leq 1000)$$$</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print <span class="tex-font-style-bf">maximum</span> possible sum of values of items that you can take home.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
3 8
3 30
4 50
5 60

<strong>Output:</strong>
90
</pre>

