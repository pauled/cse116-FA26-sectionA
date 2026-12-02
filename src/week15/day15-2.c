#include <stdio.h>

int subtract(int a, int b){
    return a-b;
}
void loadImage(int *width,int *height){
    *width=20;
    *height=40;
}
int main(){
    //basic variable
    int var=40;

    //int bob[]= new int[10];
    //int bob*=(int *)malloc((sizeof(int)*10));

    int width=0;
    int height=0;
    loadImage(&width,&height);
    printf("width:%d, height:%d\n",width,height);
/*
    printf("var %d\n",var);
    int *ptr=&var;
    printf("var %d, ptr: %d\n",var,ptr);
    printf("var %d, ptr: %d\n",var,*ptr);
    var=13;
    printf("var %d, ptr: %d\n",var,*ptr);

    var=subtract(1,5);
    printf("var %d\n",var);*/
    return 0;
}