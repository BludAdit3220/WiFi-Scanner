package com.example.wifiscanner;



import android.content.Context;
import android.graphics.Canvas;
import android.net.wifi.ScanResult;
import android.util.AttributeSet;

import com.example.wifiscanner.Util.FrequencyBand;

import java.util.Map.Entry;


public class LevelDiagram6GHz extends LevelDiagram {

    public LevelDiagram6GHz(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    public void updateDiagram(MainActivity mainActivity) {
        wlans.clear();
        for (ScanResult sr : mainActivity.getScanResults()) {
            if (Util.getFrequencyBand(sr) == FrequencyBand.SIX_GHZ) {
                handleWLANDiagramItem(sr);
            }
        }

        invalidate();
    }

    @Override
    protected void updateMeasures() {
        super.updateMeasures();
        rowsMarginLeft = getWidth() * 0.03f;
        rowsMarginRight = getWidth() * 0.03f;
    }

    @Override
    public float getXAxisPos(int frequency) {
        int start 		= Util.START_6GHZ_BAND - 10;
        int end 		= Util.END_6GHZ_BAND + 10;
        float margin 	= rowsMarginLeft + rowsMarginRight;
        int relFreq 	= frequency - start;
        int bandWidth 	= end - start;
        float mghzWidth = (innerRect.right - innerRect.left - margin) / bandWidth;

        return innerRect.left + rowsMarginLeft + mghzWidth * relFreq;
    }

    @Override
    protected void drawXAxisLabelsAndLines(Canvas canvas) {
        // x-axis label
        String s = Integer.toString(Util.START_6GHZ_BAND) + " - " + Integer.toString(Util.END_6GHZ_BAND) + " MHz";
        canvas.drawText(s, innerRect.left + innerRect.width() / 2, getHeight(), xLabelsPaint);

        // x-axis lines
        for (Entry<Integer, Integer> entry : Util.CHANNELS_6GHZ_BAND.entrySet()) {
            float posX = getXAxisPos(entry.getKey());
            canvas.drawLine(posX, innerRect.bottom, posX, innerRect.top, linesPaint);
        }
    }

    @Override
    protected void drawSSIDLabels(Canvas canvas) {
        for (WLANDiagramItem wdi : wlans) {
            drawSSIDLabel(canvas, wdi, wdi.SSID + " (CH " + Util.getChannel(wdi.frequency) + ")");
        }
    }
}