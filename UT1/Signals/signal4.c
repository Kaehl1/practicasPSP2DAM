#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <time.h>

int tiempoTranscurrido = 0;

void obtenerHora(char *buffer, size_t tam) {
    time_t ahora = time(NULL);
    struct tm *info = localtime(&ahora);
    strftime(buffer, tam, "%H:%M:%S", info);
}

void manejadorAlarma(int numSenal) {
    char hora[20];
    obtenerHora(hora, sizeof(hora));
    printf("Alarma sonando a las %s\n", hora);
}

int main() {
    signal(SIGALRM, manejadorAlarma);

    int cantidadAlarma,tiempoAlarma;
    
    printf("¿Cuantas veces sonará la alarma?\n");
    scanf("%d",&cantidadAlarma);
    printf("¿Cada cuanto tiempo sonará la alarma?\n");
    scanf("%d",&tiempoAlarma);
    

    while (cantidadAlarma > 0) {
        alarm(tiempoAlarma);
        pause();
        cantidadAlarma--;
    }

    return 0;
}