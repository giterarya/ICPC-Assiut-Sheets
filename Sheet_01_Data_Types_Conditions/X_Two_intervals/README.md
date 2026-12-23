<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/X">X. Two intervals</a></h2>
<h3>Sheet #1 (Data Types &amp; Conditions) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given the boundaries of <span class="tex-font-style-bf">2</span> intervals. Print the boundaries of their <span class="tex-font-style-bf">intersection</span>.</p><p><span class="tex-font-style-bf">Note</span>: <span class="tex-font-style-bf">Boundaries</span> mean the two ends of an interval which are the starting number and the ending number.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line contains two intervals $$$[l_1,r_1]$$$, $$$[l_2,r_2]$$$ where $$$( 1 \leq l_1, l_2,r_1,r_2 \leq 10^9 )$$$, $$$(l_1 \leq r_1 , l_2 \leq r_2)$$$.</p><p><span class="tex-font-style-bf">It's guaranteed that $$$l_1 \le r_1$$$ and $$$l_2 \le r_2$$$.</span></p>

<h3>Output</h3>
<div class="section-title">Output</div><p>If there is an <span class="tex-font-style-bf">intersection</span> between these <span class="tex-font-style-bf">2</span> intervals print its boundaries , otherwise print <span class="tex-font-style-bf">-1</span>. </p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
1 15 5 27

<strong>Output:</strong>
5 15
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p><span class="tex-font-style-bf">First Example</span> : </p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/4940bef560eed6c6f0556c60e17e1d77ba32cc96.png" style="max-width: 100.0%;max-height: 100.0%;"> </center><p><span class="tex-font-style-bf">Second Example</span> :</p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/75251160842c2780d08d9273670b4d69ae36af6c.png" style="max-width: 100.0%;max-height: 100.0%;"> </center>
