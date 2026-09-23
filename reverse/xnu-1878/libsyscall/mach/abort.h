

#define __SIGABRT 6
#define __STDERR_FILENO 2

int __getpid(void);
int __kill(int pid, int signum, int posix);

#define abort()	__kill(__getpid(), __SIGABRT, 0)
