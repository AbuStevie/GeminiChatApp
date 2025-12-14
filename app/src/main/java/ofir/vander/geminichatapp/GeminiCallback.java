package ofir.vander.geminichatapp;

public interface GeminiCallback {
    void onResponse(String text);
    void onError(String error);
}
