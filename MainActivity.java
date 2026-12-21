package com.bonktools.quest;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(13, 12, 20);
    private final int panel = Color.rgb(29, 25, 42);
    private final int purple = Color.rgb(151, 91, 255);
    private final ArrayList<Uri> sounds = new ArrayList<>();
    private final ArrayList<String> soundNames = new ArrayList<>();
    private MediaPlayer player;
    private LinearLayout content;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        showHome();
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextColor(Color.WHITE); t.setTextSize(size);
        t.setPadding(12, 10, 12, 10);
        return t;
    }

    private Button button(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label); b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple));
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(14, 10, 14, 10);
        l.setBackgroundColor(bg);
        return l;
    }

    private void shell(String page) {
        LinearLayout root = column();
        TextView title = text("BONKTOOLS  /  " + page, 22);
        title.setTextColor(Color.rgb(190, 150, 255));
        root.addView(title);

        // Each listed username receives its own decorative owner badge in this app.
        LinearLayout ownerPanel = new LinearLayout(this);
        ownerPanel.setOrientation(LinearLayout.HORIZONTAL);
        ownerPanel.setGravity(Gravity.CENTER);
        ownerPanel.setPadding(8, 6, 8, 6);
        android.graphics.drawable.GradientDrawable ownerBg =
            new android.graphics.drawable.GradientDrawable();
        ownerBg.setColor(Color.rgb(35, 28, 17));
        ownerBg.setCornerRadius(18);
        ownerBg.setStroke(1, Color.rgb(177, 131, 42));
        ownerPanel.setBackground(ownerBg);
        addOwnerBadge(ownerPanel, "@vxfs");
        addOwnerBadge(ownerPanel, "@nicktheboss567");
        root.addView(ownerPanel);

        status = text("STATUS: Standalone app ready", 13);
        status.setBackgroundColor(panel);
        root.addView(status);
        LinearLayout tabs = new LinearLayout(this);
        String[] names = {"PLAYER", "FLY", "SOUNDBOARD", "FUN", "SETTINGS"};
        for (String n : names) {
            Button b = new Button(this); b.setText(n); b.setTextSize(10);
            b.setOnClickListener(v -> showPage(n));
            tabs.addView(b, new LinearLayout.LayoutParams(0, -2, 1));
        }
        root.addView(tabs);
        ScrollView scroll = new ScrollView(this);
        content = column();
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
    }

    private void addOwnerBadge(LinearLayout parent, String username) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        item.setPadding(8, 3, 8, 3);
        GoldGradientTextView tag = new GoldGradientTextView(this);
        tag.setText("BONKTOOLS OWNER");
        tag.setTextSize(12);
        tag.setTypeface(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD);
        tag.setGravity(Gravity.CENTER);
        item.addView(tag);
        TextView name = text(username, 13);
        name.setGravity(Gravity.CENTER);
        name.setTextColor(Color.rgb(255, 239, 194));
        name.setTypeface(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD);
        item.addView(name);
        parent.addView(item, new LinearLayout.LayoutParams(0, -2, 1));
    }

    private void showHome() { showPage("PLAYER"); }

    private void showPage(String page) {
        shell(page);
        if (page.equals("PLAYER")) {
            content.addView(text("BONKTOOLS launcher", 20));
            content.addView(text("BONKTOOLS LOADER • Standalone companion launcher. A compatible authorized game integration is still required for an in-game overlay.", 15));
            content.addView(button("LAUNCH BONKOUT", () -> {
                status.setText("STATUS: Launch request sent (if Bonkout is installed)");
                Intent launch = getPackageManager().getLaunchIntentForPackage("com.bonkout.game");
                if (launch != null) startActivity(launch);
                else Toast.makeText(this, "Bonkout package was not detected. Open Bonkout normally.", Toast.LENGTH_LONG).show();
            }));
            content.addView(text("The Bonkout package name may differ. This button is a placeholder until the correct package is known.", 12));
            content.addView(text("Player controls shown here are preview settings only until an official/compatible game integration exists.", 13));
            content.addView(button("Infinite health (preview toggle)", () -> toast("Preview only — not connected to Bonkout")));
            content.addView(button("Ragdoll off (preview toggle)", () -> toast("Preview only — not connected to Bonkout")));
            content.addView(button("Unlimited stamina (preview toggle)", () -> toast("Preview only — not connected to Bonkout")));
        } else if (page.equals("FLY")) {
            content.addView(text("FLY CONTROLS", 20));
            content.addView(text("Fly settings are UI previews only. A separate Android app cannot read Quest controller input or move the Bonkout player without game-side integration.", 14));
            content.addView(button("Toggle fly (preview)", () -> toast("Preview only — no in-game effect")));
            content.addView(text("Speed: adjustable in a future compatible integration.", 13));
        } else if (page.equals("SOUNDBOARD")) {
            content.addView(text("LOCAL SOUNDBOARD", 20));
            content.addView(button("IMPORT AUDIO", this::pickAudio));
            content.addView(button("STOP PLAYBACK", this::stopAudio));
            for (int i = 0; i < sounds.size(); i++) {
                final int index = i;
                content.addView(button(soundNames.get(i), () -> playAudio(sounds.get(index))));
            }
            content.addView(text("MIC OUTPUT", 20));
            content.addView(text("Goal: let other players hear selected sounds through your microphone. This screen is a setup preview only: Android does not let an ordinary app inject its playback into another app's microphone. A compatible virtual-microphone/audio-routing module and permissions would be required.", 13));
            content.addView(button("PUSH-TO-TALK (preview)", () -> toast("Mic routing is not connected")));
            content.addView(button("MIC OUTPUT: OFF (preview)", () -> toast("Mic routing is not connected")));
            content.addView(button("STOP ALL SOUND", this::stopAudio));
            content.addView(text("The soundboard can play audio locally now. Other players will not hear it until compatible microphone routing is installed and configured.", 12));
        } else if (page.equals("FUN")) {
            content.addView(text("FUN TOOLS", 20));
            content.addView(button("Random sound", () -> {
                if (sounds.isEmpty()) toast("Import audio first");
                else playAudio(sounds.get((int)(Math.random() * sounds.size())));
            }));
            content.addView(text("More local soundboard shortcuts can be added here.", 13));
        } else {
            content.addView(text("SETTINGS", 20));
            content.addView(text("Theme: Black / Purple", 14));
            content.addView(text("Menu layout: Standalone companion app preview", 14));
            content.addView(text("Wrist attachment, X-button input, and in-game overlay require compatible Quest/game integration.", 13));
        }
    }

    private void pickAudio() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.setType("audio/*"); i.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(i, 41);
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == 41 && result == RESULT_OK && data != null && data.getData() != null) {
            Uri uri = data.getData();
            getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
            sounds.add(uri);
            String name = uri.getLastPathSegment();
            soundNames.add(name == null ? "Imported sound " + sounds.size() : name);
            showPage("SOUNDBOARD");
        }
    }

    private void playAudio(Uri uri) {
        stopAudio();
        try {
            player = new MediaPlayer();
            player.setDataSource(this, uri);
            player.setOnPreparedListener(MediaPlayer::start);
            player.prepareAsync();
        } catch (Exception e) { toast("Could not play this audio file"); }
    }

    private void stopAudio() {
        if (player != null) {
            try { if (player.isPlaying()) player.stop(); } catch (Exception ignored) {}
            player.release(); player = null;
        }
    }

    private void toast(String message) { Toast.makeText(this, message, Toast.LENGTH_SHORT).show(); }

    // Animated gold gradient for the owner label.
    private static class GoldGradientTextView extends TextView {
        private android.graphics.LinearGradient gradient;
        private final android.graphics.Matrix matrix = new android.graphics.Matrix();
        private android.animation.ValueAnimator animator;

        GoldGradientTextView(android.content.Context context) {
            super(context);
            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }

        @Override protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            if (w > 0) {
                gradient = new android.graphics.LinearGradient(
                    0, 0, Math.max(w, 1), 0,
                    new int[] {
                        Color.rgb(151, 103, 22),
                        Color.rgb(255, 238, 166),
                        Color.rgb(218, 164, 53),
                        Color.rgb(255, 248, 207),
                        Color.rgb(151, 103, 22)
                    },
                    null,
                    android.graphics.Shader.TileMode.CLAMP
                );
                getPaint().setShader(gradient);
                startGradientAnimation(w);
            }
        }

        private void startGradientAnimation(int width) {
            if (animator != null) animator.cancel();
            animator = android.animation.ValueAnimator.ofFloat(0f, 1f);
            animator.setDuration(2600);
            animator.setRepeatCount(android.animation.ValueAnimator.INFINITE);
            animator.setInterpolator(new android.view.animation.LinearInterpolator());
            animator.addUpdateListener(a -> {
                float p = (Float) a.getAnimatedValue();
                matrix.setTranslate((p * 2f - 1f) * width, 0);
                if (gradient != null) gradient.setLocalMatrix(matrix);
                invalidate();
            });
            animator.start();
        }

        @Override protected void onDetachedFromWindow() {
            if (animator != null) animator.cancel();
            super.onDetachedFromWindow();
        }
    }

    @Override protected void onDestroy() { stopAudio(); super.onDestroy(); }
}
