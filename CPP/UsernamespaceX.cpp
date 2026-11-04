#include<iostream>
using namespace std;
    
namespace PPA
{
    int i = 11;
} // namespace PPA

namespace LB
{
    int j = 21;
} // namespace LB

using namespace LB;

int main()
{
    cout<<PPA::i<<"\n";
    cout<<LB::j<<"\n";

    return 0;
}

