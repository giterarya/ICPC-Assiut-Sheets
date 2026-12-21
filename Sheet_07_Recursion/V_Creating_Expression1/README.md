<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/V">V. Creating Expression1</a></h2>
<h3>Sheet #7 (Recursion) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given two numbers $$$N$$$ ,$$$X$$$ and an array $$$A$$$ of $$$N$$$ numbers. Determine if there is a way to put '+' or '-' signs between every two numbers in the array $$$A$$$ in order to make an expression that is equal to $$$X$$$. </p><p><span class="tex-font-style-bf">Note:</span> Solve this problem using recursion. </p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains two numbers $$$N$$$ and $$$X$$$ $$$(1 \leq N \leq 20, -10^9 \leq X \leq 10^9)$$$.</p><p>Second line contains $$$N$$$ distinct numbers $$$A_1,A_2,....A_N$$$ $$$(1 \leq A_i \leq 10^5)$$$.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print "<span class="tex-font-style-bf">YES</span>" if you can put '+' or '-' signs between every two number to create an expression that is equal to $$$X$$$ otherwise, print "<span class="tex-font-style-bf">NO</span>".</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
5 5
1 2 3 4 5

<strong>Output:</strong>
YES
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>In the first example: <span class="tex-font-style-bf">1 - 2 - 3 + 4 + 5 = 5</span></p>
