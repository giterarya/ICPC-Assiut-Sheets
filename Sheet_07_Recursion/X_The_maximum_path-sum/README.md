<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/X">X. The maximum path-sum</a></h2>
<h3>Sheet #7 (Recursion) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a matrix $$$A$$$ of size $$$N$$$*$$$M$$$. Print the <span class="tex-font-style-bf">maximum sum</span> of numbers that can be obtained when you take a path from $$$A_{1, 1}$$$ to $$$A_{N, M}$$$.</p><p>If you stay in $$$A_{i, j}$$$ you can only go to : </p><ul> <li> $$$A_{i+1, j}$$$ if and only if $$$i \le N$$$ </li><li> $$$A_{i, j+1}$$$ if and only if $$$j \le M$$$ </li></ul><p><span class="tex-font-style-bf">Note:</span> Solve this problem using recursion.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains two numbers $$$N$$$ and $$$M$$$ $$$(1 \leq N,M \leq 10)$$$ $$$N$$$ donates number of rows and $$$M$$$ donates number of columns.</p><p>Next $$$N$$$ lines each of them will contain $$$M$$$ numbers $$$(-10^5 \leq A_{i,j} \leq 10^5)$$$.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print the <span class="tex-font-style-bf">maximum sum</span> of numbers can be obtained.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
3 3
5 2 4
1 3 5
9 2 7

<strong>Output:</strong>
24
</pre>

