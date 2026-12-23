<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/Z">Z. Hard Compare</a></h2>
<h3>Sheet #1 (Data Types &amp; Conditions) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given <span class="tex-font-style-bf">4</span> numbers $$$A, B, C$$$ and $$$D$$$. If $$$A^B$$$ &gt; $$$C^D$$$ print "<span class="tex-font-style-bf">YES</span>" otherwise, print "<span class="tex-font-style-bf">NO</span>".</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line containing <span class="tex-font-style-bf">4</span> numbers $$$A, B, C$$$ and $$$D$$$ $$$(1 \le A, C \le 10^7)$$$ , $$$(1 \le B, D \le 10^{12})$$$</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print "<span class="tex-font-style-bf">YES</span>" or "<span class="tex-font-style-bf">NO</span>" according to the problem above.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
3 2 5 4

<strong>Output:</strong>
NO

</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p><span class="tex-font-style-bf">First Example</span> : </p><p>$$$3^2$$$ = 9 and $$$5^4$$$ = 625 then <span class="tex-font-style-bf">9 &lt; 625</span> so the answer is <span class="tex-font-style-bf">NO</span>.</p><p><span class="tex-font-style-bf">Second Example</span> : </p><p> $$$5^2$$$ = 25 and $$$4^2$$$ = 16 then <span class="tex-font-style-bf">25 &gt; 16</span> so the answer is <span class="tex-font-style-bf">YES</span>.</p><p><span class="tex-font-style-bf">Third Example</span> : </p><p>$$$5^2$$$ = 25 and $$$5^2$$$ = 25 then <span class="tex-font-style-bf">25 = 25</span> so the answer is <span class="tex-font-style-bf">NO</span>.</p>
