<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/E">E. Base Converssion</a></h2>
<h3>Sheet #7 (Recursion) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number <span class="tex-span"><i>N</i></span>. Print the binary equivalent of <span class="tex-span"><i>N</i></span>. </p><p><span class="tex-font-style-bf">Note:</span> Solve this problem using recursion.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains a number <span class="tex-span"><i>T</i></span> <span class="tex-span">(1 ≤ <i>T</i> ≤ 10<sup class="upper-index">4</sup>)</span> number of test cases. </p><p>Next <span class="tex-span"><i>T</i></span> lines will contain a number <span class="tex-span"><i>N</i></span> <span class="tex-span">(1 ≤ <i>N</i> ≤ 10<sup class="upper-index">9</sup>)</span>.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>For each test case print a single line contains the answer according to the required above.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
2103
<strong>Output:</strong>
101011
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p><span class="tex-font-style-bf">To convert decimal number to binary </span> : </p><p>A decimal integer can be converted to binary by dividing it by 2.</p><p>Take the quotient, and keep dividing it by 2, until you reach zero.</p><p>Each time you perform this division, take note of the remainder. Now reverse the remainders list, and you get the number in binary form</p><p><span class="tex-font-style-bf">Example to convert 29 to binary </span> </p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/d6c8fe3363923ec7b125d248296fbdddbeb8bb1d.png" style="max-width: 100.0%;max-height: 100.0%;"> </center><p>for more details visit this <a href="https://flaviocopes.com/converting-decimal-to-binary/">https://flaviocopes.com/converting-decimal-to-binary/</a>.</p>
