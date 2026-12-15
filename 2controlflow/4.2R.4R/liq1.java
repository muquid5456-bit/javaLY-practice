/*PS C:\coding> cd javaLY/2controlflow/4.2R.4R/
PS C:\coding\javaLY\2controlflow\4.2R.4R> javac liq1.java                
PS C:\coding\javaLY\2controlflow\4.2R.4R> java liq1                      
371
your number is armstrong
PS C:\coding\javaLY\2controlflow\4.2R.4R> */





/*Tum bilkul sahi point pakad rahe ho. Programming mein kuch cheezein pehle se **jaanna** zaroori hoti hain:

- do numbers add karne ke liye `+`
- compare karne ke liye `==`
- repeat karne ke liye loop
- last digit nikalne ke liye `% 10`
- last digit hatane ke liye `/ 10`

Inhe na jaante ho toh logic nahi, **syntax/tool knowledge** ki kami hoti hai. Google ya AI se ye seekhna cheating nahi hai.

Logic building ka matlab ye nahi ki tum bina kisi knowledge ke sab invent karo. Logic building ka matlab hai:

> Jo tools tum jaante ho, unmein se problem ke liye sahi tool choose karna.

Example: Tumhe `% 10` pata hai. Ab question hai “number ke digits ka sum nikalo.” Tum sochoge:

```text
Har digit alag nikalni padegi
Last digit kaise milegi? % 10
Last digit hatani padegi? / 10
Ye baar-baar karna hai? while loop
```

Yahi logic building hai. `% 10` khud discover karna logic building nahi hai; ye ek programming technique seekhna hai.

## AI/Google ko kaise use karo

AI se poochna band mat karo. Bas poora solution lene ki habit badlo.

### Level 1: Concept

Poocho:

> Java mein `% 10` kya karta hai? Examples ke saath samjhao, code mat do.

### Level 2: Hint

Poocho:

> Mujhe digits ka sum banana hai. Sirf ek hint do, poora code nahi.

### Level 3: Pseudocode check

Khud likho:

```text
number ka last digit nikalo
sum mein add karo
last digit remove karo
jab tak number zero na ho repeat karo
```

Phir poochho:

> Kya mera pseudocode sahi hai? Galat ho toh sirf galti batao.

### Level 4: Code review

Code khud likhne ke baad poochho:

> Mera code check karo. Poora replacement code mat do; line-by-line hints do.

## Agar sochte hi reh jao toh?

Ek fixed limit rakho:

```text
10 minutes: khud try
5 minutes: concept/hint search
10 minutes: dobara khud code
phir solution dekho
```

Solution dekhne ke baad kaam khatam nahi hota. Ye 3 kaam karo:

1. Solution band karke khud se dobara likho.
2. Har line ka reason apni language mein likho.
3. Same logic ko doosre question par apply karo.

Example:

- Armstrong number
- digit sum
- number reverse
- palindrome
- digit count

Agar solution dekhne ke baad tum sirf copy karte ho, learning kam hogi. Agar solution dekhkar **khud dobara likhte aur modify karte ho**, toh learning hogi.

Sabse important baat:

> AI se answer lene se logic building kharab nahi hoti. AI par bina soche depend rehne se hoti hai.

Tumhe AI chhodna nahi hai. Tumhe AI ko **answer machine** se **hint machine** banana hai. Tum abhi beginner ho, isliye tools seekhna aur logic banana dono parallel chalenge. Pehle saari Java knowledge aane ka wait karoge toh kabhi start nahi hoga. */





/*Abhi tum ye karo:

## Step 1: Current code band karo

`liq1.java` ko dekho mat. Ek paper ya new file lo aur question likho:

> Check karo ki number Armstrong hai ya nahi.

## Step 2: Pehle sirf ye table banao

| Code/Step | Iska kaam kya hai? |
|---|---|
| `Scanner` | User se number lene ke liye |
| `n1` | Original number bachane ke liye |
| `n2` | Calculation karne ke liye copy |
| `n3` | Digits count karne ke liye |
| `% 10` | Last digit nikalne ke liye |
| `/ 10` | Last digit hatane ke liye |
| `while` | Jab tak digits bachi hain tab tak repeat |
| `for` | Digit ko required times multiply karne ke liye |
| `num` | Sab powers ka sum |
| `if` | Sum ko original number se compare karne ke liye |

Yehi hota hai **“har line ka reason apni language mein likhna.”**

Example:

```java
n2 = n2 / 10;
```

Reason:

> `n2` ke last digit ko remove karne ke liye. Jaise `371 / 10 = 37`.

```java
int last = n2 % 10;
```

Reason:

> `n2` ka last digit nikalne ke liye. Jaise `371 % 10 = 1`.

## Step 3: Ab solution dobara likho

Code dekhkar copy nahi karna. Yaad na aaye toh pehle table dekho. Phir bhi na aaye toh sirf mujhse ek hint poochho:

> Armstrong program ka sirf next hint do, code nahi.

## Step 4: Apne code ko test karo

Input:

```text
371
```

Expected:

```text
your number is armstrong
```

Input:

```text
123
```

Expected:

```text
your number is not armstrong
```

## Abhi tumhe poori Java nahi seekhni

Tumhe abhi sirf ye chhota toolkit chahiye:

```java
int
Scanner
while
for
if-else
%
/
*
+
==
```

Programming seekhte waqt pehle knowledge collect nahi hoti, balki problem solve karte hue knowledge aati hai.

Tumhara abhi ka exact task:
 
1. `371` ka manual dry run karo.
2. Upar wali table apne words mein likho.
3. Code bina dekhe dobara likho.
4. Compile/run karo.
5. Jahan atko, mujhe sirf woh line bhejo.

Poora solution turant mat maangna. Lekin bilkul akela bhi mat fasna. **Pehle khud try, phir hint, phir dobara khud try**: yahi balanced tareeka hai.




*/
//program to check whether a number is armstrong number or not?
//jaan nikal gai 
/*import java.util.Scanner;
class liq1 
{
    public static void main(String[] args) 
    {
        Scanner q1 = new Scanner(System.in);
        int n1 = q1.nextInt();//371
        int n2 = n1;//371//,37,3,0
        int n3 = 0;//1,2,3
        int num = 0;//1,0+1/343,1+343/27,343+27=371
        while (n2 > 0)//t,t,t,f stop
            {
            n3++;//1,2,3
            n2 = n2 / 10;//37,3,0
            }
            n2=n1;//371//,37,3,0
            while(n2>0)//t,t,t,f
            {
        int last = n2 % 10;//1,7,3
        n2=n2/10;//37,3,0
        int n4=1;
        for(int i=0;i<n3;i++)//t,t,t,f
        {
        n4=n4*last;// 1*1,1*1,1*1/1*7,7*49,49*7/1*3,3*3,9*3
        }
        num+=n4;
    }
        if (num == n1)  
            {
            System.out.println("your number is armstrong");
        }
         else 
            {
            System.out.println("your number is not armstrong");
        }
            q1.close();// imp
    }
}*/





import java.util.Scanner;
class liq1
{
public static void main(String[]args)
{
    Scanner Scanner=new Scanner(System.in);
    int orignalnum=Scanner.nextInt();
    int copy=orignalnum;
    int count=0;
int digitsum=0;
while(copy>0)
{
    count++;
    copy=copy/10;
}
copy=orignalnum;
while(copy > 0)
{
int last=copy%10;
copy=copy/10;
int multi=1;
for(int i=0; i<count;i++)
{
    multi=multi*last;
}
digitsum += multi;
}
if(orignalnum==digitsum)
{
    System.out.println("your number is Armstrong");
}
else
    System.out.println("your number is not a armstrong ");
 Scanner.close();
}
}