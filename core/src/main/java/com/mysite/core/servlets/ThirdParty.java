//package com.mysite.core.servlets;
//
//import org.apache.sling.api.SlingHttpServletRequest;
//import org.apache.sling.api.SlingHttpServletResponse;
//import org.apache.sling.api.servlets.SlingAllMethodsServlet;
//import org.apache.sling.servlets.annotations.SlingServletPaths;
//import org.json.JSONArray;
//import org.json.JSONException;
//import org.json.JSONObject;
//import org.osgi.service.component.annotations.Component;
//
//import javax.servlet.Servlet;
//import java.io.IOException;
//
//import org.apache.http.client.methods.CloseableHttpResponse;
//import org.apache.http.client.methods.HttpPost;
//import org.apache.http.entity.StringEntity;
//import org.apache.http.impl.client.CloseableHttpClient;
//import org.apache.http.impl.client.HttpClients;
//import org.apache.http.util.EntityUtils;
//
//    @Component(service = Servlet.class)
//    @SlingServletPaths(value = "/bin/thirdpartygetgemini")
//    public class ThirdParty extends SlingAllMethodsServlet {
//
//
//        private final String geminiApiKey = "AIzaSyCKWI7Z5WxdYbarO0oHav1XWj4le9wHAxY";
//
//
//        private final String geminiApiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent";
//
//        @Override
//        protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response) throws JSONException {
//            String prompt = request.getParameter("prompt");
//            String responseText = "Error: Prompt was empty.";
//
//            if (prompt != null && !prompt.trim().isEmpty()) {
//                try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
//                    // **NEW**: API Key is now a URL parameter
//                    HttpPost httpPost = new HttpPost(geminiApiUrl + "?key=" + geminiApiKey);
//                    httpPost.setHeader("Content-Type", "application/json");
//
//                    JSONObject part = new JSONObject().put("text", prompt);
//                    JSONObject content = new JSONObject().put("parts", new JSONArray().put(part));
//                    JSONObject payload = new JSONObject().put("contents", new JSONArray().put(content));  //reverse order
//
//                    httpPost.setEntity(new StringEntity(payload.toString(), "UTF-8"));
//
//                    try (CloseableHttpResponse apiResponse = httpClient.execute(httpPost)) {
//                        String result = EntityUtils.toString(apiResponse.getEntity());
//                        JSONObject jsonResponse = new JSONObject(result);
//
//                        if (jsonResponse.has("error")) {
//                            String errorMessage = jsonResponse.getJSONObject("error").getString("message");
//                            responseText = "Gemini API Error: " + errorMessage;
//                        }
//
//                        else if (jsonResponse.has("candidates")) {
//                            responseText = jsonResponse.getJSONArray("candidates")
//                                    .getJSONObject(0)
//                                    .getJSONObject("content")
//                                    .getJSONArray("parts")
//                                    .getJSONObject(0)
//                                    .getString("text");
//                        } else {
//                            responseText = "Unexpected response from Gemini.";
//                        }
//                    }
//                } catch (Exception e) {
//                    responseText = "Error communicating with Gemini API: " + e.getMessage();
//                }
//            }
//
//            response.setContentType("application/json");
//            response.setCharacterEncoding("UTF-8");
//            JSONObject finalResponse = new JSONObject();
//            finalResponse.put("answer", responseText.trim());
//            response.getWriter().write(finalResponse.toString());
//        }
//    }
//
