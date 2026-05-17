#include <stdio.h>
// #include <mpi.h>

int main(int argc, char* argv[])
{
    int rank, size;

    MPI_Init(&argc, &argv);
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);   // process ID
    MPI_Comm_size(MPI_COMM_WORLD, &size);   // total processes

    int num[20];
    
    // Initialize array at root
    if(rank == 0) {
        for(int i = 0; i < 20; i++) {
            num[i] = i + 1;
        }
    }

    int local_arr[5];   // each process gets 5 elements
    int local_sum = 0;

    // Distribute data to all processes
    MPI_Scatter(num, 5, MPI_INT, local_arr, 5, MPI_INT, 0, MPI_COMM_WORLD);

    // Calculate local sum
    for(int i = 0; i < 5; i++) {
        local_sum += local_arr[i];
    }

    printf("Local sum at process %d is %d\n", rank, local_sum);

    int total_sum = 0;

    // Gather all local sums at root
    MPI_Reduce(&local_sum, &total_sum, 1, MPI_INT, MPI_SUM, 0, MPI_COMM_WORLD);

    // Final output at root
    if(rank == 0) {
        printf("\nFinal sum = %d\n", total_sum);
    }

    MPI_Finalize();
    return 0;
}