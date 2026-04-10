class FrequentCharacter{
public static void main(String[] args){

String str = "Programming";
str = str.toLowerCase();

int[] freq = new int[26];

for(int i=0;i<str.length();i++){
char ch = str.charAt(i);

if(ch>='a' && ch<='z'){
freq[ch-'a']++;
}
}
int max = freq[0];
char result = 'a';

for (int i=0;i<26;i++){
if(freq[i]>max){
max = freq[i];
result = (char)(i+'a');
}
}
System.out.println("Most Frequent character:" +result);
System.out.println("Frequency:"+max);
}
}