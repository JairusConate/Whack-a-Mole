package com.example.assignmenttwo;
import android.widget.ImageView;
public class Mole {
    private ImageView imageView;
    private boolean isVisible = false;
    private int index;

    public Mole(ImageView imageView, int index) {
        this.imageView = imageView;
        this.index = index;
        setVisible(false); // Start hidden
    }

    /**
     * Show or hide the mole
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
        if (visible) {
            // Show mole image (you can customize these drawable names)
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            // Show empty hole
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }

    /**
     * Check if mole is currently visible
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Get the underlying ImageView
     */
    public ImageView getImageView() {
        return imageView;
    }

    /**
     * Get mole's index
     */
    public int getIndex() {
        return index;
    }
}