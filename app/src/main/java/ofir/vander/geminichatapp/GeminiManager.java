package ofir.vander.geminichatapp;

import android.os.AsyncTask;

import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.Content;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.common.util.concurrent.ListenableFuture;
import ofir.vander.geminichatapp.BuildConfig;

public class GeminiManager {

    public static void ask(String prompt, GeminiCallback callback) {
        new GeminiTask(prompt, callback).execute();
    }

    private static class GeminiTask extends AsyncTask<Void, Void, String> {

        String prompt;
        GeminiCallback callback;
        String error = null;

        GeminiTask(String prompt, GeminiCallback callback) {
            this.prompt = prompt;
            this.callback = callback;
        }

        @Override
        protected String doInBackground(Void... voids) {
            try {
                String apiKey = BuildConfig.GEMINI_API_KEY;

                GenerativeModel gm = new GenerativeModel(
                        "gemini-2.5-flash",
                        apiKey
                );

                GenerativeModelFutures model =
                        GenerativeModelFutures.from(gm);

                Content content =
                        new Content.Builder().addText(prompt).build();

                ListenableFuture<GenerateContentResponse> response =
                        model.generateContent(content);

                return response.get().getText();

            } catch (Exception e) {
                error = e.getMessage();
                return null;
            }
        }

        @Override
        protected void onPostExecute(String result) {
            if (result != null) {
                callback.onResponse(result);
            } else {
                callback.onError(error);
            }
        }
    }
}
