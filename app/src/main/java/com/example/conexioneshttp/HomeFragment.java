package com.example.conexioneshttp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.conexioneshttp.databinding.FragmentHomeBinding;
import com.example.conexioneshttp.posts.Post;
import com.example.conexioneshttp.posts.PostAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private PostAdapter adapter;
    private List<Post> postList=new ArrayList<>();
    private final String URL_JSON_POST="https://jsonplaceholder.typicode.com/posts";


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding=FragmentHomeBinding.inflate(inflater,container,false);
        adapter=new PostAdapter(postList);
        binding.recycleViewPosts.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recycleViewPosts.setAdapter(adapter);

        binding.buttonGet.setOnClickListener(v -> sendGetRequest());
        // Inflate the layout for this fragment
        return binding.getRoot();
    }

    /*@Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Button botonGet=view.findViewById(R.id.buttonGet);
        botonGet.setOnClickListener(v->sendGetRequest());
    }*/

    private void sendGetRequest() {
        new Thread(() ->{
            List<Post> fetchedPost=new ArrayList<>();
            try{
                URL url=new URL(URL_JSON_POST);
                HttpURLConnection conn=(HttpURLConnection)url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                conn.connect();
                System.out.println("Conexion Abierta con URL: "+URL_JSON_POST);

                int responseCode=conn.getResponseCode();

                if(responseCode==HttpURLConnection.HTTP_OK){
                    System.out.println("Conexion establecida");

                    BufferedReader reader=new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder respose=new StringBuilder();
                    String line;
                    while((line=reader.readLine())!=null){
                        respose.append(line);

                    }
                    JSONArray jsonArray=new JSONArray(respose.toString());
                    for(int i=0;i<jsonArray.length();i++){
                        JSONObject obj =jsonArray.getJSONObject(i);
                        Post post =new Post(
                                obj.getInt("userId"),
                                obj.getInt("id"),
                                obj.getString("title"),
                                obj.getString("body")
                        );
                        fetchedPost.add(post);
                    }
                }
                requireActivity().runOnUiThread(() -> {
                    adapter.setPosts(fetchedPost);
                });


            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
}