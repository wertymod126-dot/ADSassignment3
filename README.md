>**Assignment ADS 3**                 
**Student:** Shangerey Adilbek  
**Group:** SE-2513

For this assignment I have chosen these specific algorithms:

Basic sort: **Bubble Sort**                 
Advanced sort: **Merge sort**                  
Searching type: **Linear Search**                 

B.  

Bubble sort works by going through an array and comparing adjacent elements,in case where adjacent elements are in wrong order it swaps them. In the result, the last element pops up at the top of the array like a bubble hence the name.
Time complexity of a bubble sort is O(n^2) because it uses nested loops to go through an array and check if they are in wrong order.

Merge sort works by splitting the array right in the middle into left and right parts,which then get split aswell until there is only 1 element left in the array. Then the helper method merge stitches the arrays back together in right order.
Time complexity of a merge sort is O(nlogn) because it uses divide and conquer approach.

Linear search works by going through array elements until match with the target argument is found. 
Time complexity of linear search is O(n) on average case.

C.
<img width="476" height="224" alt="изображение" src="https://github.com/user-attachments/assets/4b486c63-a318-4064-8402-a86b18d241b6" />
<img width="511" height="229" alt="изображение" src="https://github.com/user-attachments/assets/4768f7cc-2019-4a84-963c-704f8c7f6fca" />
<img width="529" height="227" alt="изображение" src="https://github.com/user-attachments/assets/38a1726e-939e-4e61-8548-a232dde69a10" />


E.

I have learned that algorithms  effeciency is directly connected to how a system scales. While basic algorithms like bubble sort are easy to understand and implement,the quadratic growth makes it highly unefficient for large sets of data. On the other hand , merge sort uses "divive and conquer" approach, where breaking big problem into smaller tasks makes it efficient even when the input size grows.
Theres definetily a differance between theoretical big o notation and practical performance. For example linear search's time  complexity is O(n) but it can be faster or slower than that depending on where the target element is located in the array.
By far the most challenges i faced during implementation is Merge sort and usage of nano time because merge sort was a tricky concept for me and i couldnt seem to crack the code of it for a while. 
