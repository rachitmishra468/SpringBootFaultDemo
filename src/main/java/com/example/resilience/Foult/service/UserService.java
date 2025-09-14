package com.example.resilience.Foult.service;

import com.example.resilience.Foult.feign.PostClient;
import com.example.resilience.Foult.model.Post;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.apache.commons.lang3.IntegerRange;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.IntStream;

@Service
public class UserService {

    private final PostClient postClient;

    RestTemplate restTemplate = new RestTemplate();

    public UserService(PostClient postClient) {
        this.postClient = postClient;
    }

    @RateLimiter(name = "userservice" , fallbackMethod = "ratelimiter")
    public Post[] getUsername(){

        Post[]  user = restTemplate.getForObject("https://jsonplaceholder.typicode.com/posts/", Post[].class);
        return user;
    }



    public String ratelimiter(Throwable t){
        return "Too many requests! Please try again later.";
    }

    public CompletableFuture<Post[]> getPost() throws InterruptedException {
        CompletableFuture<Post[]> call1 = CompletableFuture.supplyAsync(postClient::getPost);
        CompletableFuture<Post[]> call2 = CompletableFuture.supplyAsync(postClient::getPost);
        CompletableFuture<Post[]> call3 = CompletableFuture.supplyAsync(postClient::getPost);
        lock();

        return  CompletableFuture.allOf(call1,call2,call3).thenApply(v->{
            List<Post> combinedList = new ArrayList<>();
            combinedList.addAll(Arrays.asList(call1.join()));
            combinedList.addAll(Arrays.asList(call2.join()));
            combinedList.addAll(Arrays.asList(call3.join()));

            // Convert back to array
            return combinedList.toArray(new Post[0]);


        });

    }




    public void Seemaphore()  throws  InterruptedException{
        Semaphore semaphore = new Semaphore(2);

        semaphore.acquire();

        semaphore.release();


        IntStream.range(0,5).forEach(i->{
            Runnable task =()->{

                System.out.println(Thread.currentThread().getName() + " waiting for permit---"+i);
                try {
                    semaphore.acquire();
                    Thread.sleep(2000); // simulate work
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    System.out.println(Thread.currentThread().getName()+" --- release  of "+i);
                    semaphore.release();
                }
                System.out.println(Thread.currentThread().getName()+" --- value of "+i);
            };
            Thread t = new Thread(task);
            t.start();

        });


    }


    public void lock(){

        CyclicBarrier cyclicBarrier = new CyclicBarrier(2 , ()->{
            System.out.println("Task done");
        });
        ReentrantLock lock = new ReentrantLock();
        IntStream.range(0 , 5 ).forEach(
                i->{
                    Runnable run =()->{
                        lock.lock();
                        try {
                            System.out.println(Thread.currentThread().getName() + " waiting for permit---"+i);
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }finally {
                            lock.unlock();
                            System.out.println(Thread.currentThread().getName() + " Unlock "+i);
                            try {
                                cyclicBarrier.await();
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            } catch (BrokenBarrierException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    };

                    Thread t = new Thread(run);
                    t.start();
                }
        );

    }




}
