<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/W">W. Reach Value</a></h2>
<h3>Sheet #7 (Recursion) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number $$$N$$$. Initially you have a value equal <span class="tex-font-style-bf">1</span> and you can perform one of the following operation any number of times: </p><ol> <li> Multiply your current value by 10. </li><li> Multiply your current value by 20. </li></ol><p>Determine if your value can reach $$$N$$$ or not.</p><p><span class="tex-font-style-bf">Note:</span> Solve this problem using recursion.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains a number $$$T$$$ $$$(1 \le T \le 100 )$$$ number of test cases.</p><p>Next $$$T$$$ lines will contain a number $$$N$$$ $$$(1 \le N \le 10^{12})$$$.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>For each test case print "<span class="tex-font-style-bf">YES</span>" if your value can reach exactly $$$N$$$ otherwise, print "<span class="tex-font-style-bf">NO</span>".</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
5
1
2
10
25
200

<strong>Output:</strong>
YES
NO
YES
NO
YES

</pre>

