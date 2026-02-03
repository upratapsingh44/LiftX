#include <iostream>
using namespace std;
class carrental
{
    public:
    int rent;
    int carmodel,perdayrent
    void getdata()
    {
        cout<<"enter for how many day you want a bike:";
        cin>>carmodel>>perdayrent;


    }
    void display()
    {
        cout<<"car details:";
        cout<<"\nCar model=:"<<carmodel;
        cout<<"\nper day rent="<<perdayrent;
    }
    void callrent(int days)
    {    rent=days*perdayrent;
        cout<<"\ntotal rent is:"<<rent;
    }
};
int Main()
{
    carrental ob;
    ob.getdata();
    ob.display();
    int days;
    cout<<"/nenter no of days for which you want car:";
    cin>>days;
    ob.callrent(days);
    return 0;

}