#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>

int pipe1[2];

void manejadorP2(int sig){
    int num;
    read(pipe1[0], &num, sizeof(num));
    printf("Numero par %d recibido por el proceso P2 PID: %d\n", num, getpid());
}

void manejadorP3(int sig){
    int num;
    read(pipe1[0], &num, sizeof(num));
    printf("Numero impar %d recibido por el proceso P3 PID: %d\n", num, getpid());
}

void finalizar(int sig){
    printf("Finalizando proceso Hijo PID: %d\n", getpid());
    exit(0);
}

int main() {
    pid_t pid, pid2;
    pipe(pipe1);
    pid = fork();
    if (pid == 0)
    {
        //Proceso P2
        signal(SIGUSR1, manejadorP2);
        signal(SIGINT, finalizar);
        while (1)
        {
            pause();
        }
    }else{
        //Proceso P1
        pid2 = fork();
        if (pid2 == 0)
        {
            //Proceso P3
            signal(SIGUSR2, manejadorP3);
            signal(SIGINT, finalizar);
            
            while (1)
            {
                pause();
            }
        }else{
            //Proceso P1
            int num;
            do{
                printf("Introduce un numero: ");
                scanf("%d", &num);
                write(pipe1[1], &num, sizeof(num));
                if (num % 2 == 0)
                {
                    kill(pid, SIGUSR1);
                }else{
                    kill(pid2, SIGUSR2);
                }
            }while(num != 0);
            if (num == 0)
            {
                kill(pid, SIGINT);
                kill(pid2, SIGINT);
                printf("Finalizando proceso Padre PID: %d\n", getpid());
                return 0;
            }
        }
    }
}