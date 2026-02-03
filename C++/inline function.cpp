#include<iostream>
using namespace std;
class sample
{
    public:
    inline void sum(int a, int b);
};
void sample::sum(int a, int b)
{
    cout<<"the sum is"<<a+b;
}
int main()
{
    sample b;
    b.sum(2,3);
}