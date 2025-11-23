package com.example.wifiscanner;

import android.content.Context;
import android.graphics.Canvas;
import android.net.wifi.ScanResult;
import android.util.AttributeSet;

import com.example.wifiscanner.Util.FrequencyBand;

import java.util.Map.Entry;


public class LevelDiagram24GHz extends LevelDiagram {

    public LevelDiagram24GHz(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    public void updateDiagram(MainActivity mainActivity) {
        wlans.clear();
        for (ScanResult sr : mainActivity.getScanResults()) {
            if (Util.getFrequencyBand(sr) == FrequencyBand.TWO_FOUR_GHZ) {
                handleWLANDiagramItem(sr);
            }
        }

        invalidate();
    }

    @Override
    protected void updateMeasures() {
        super.updateMeasures();
        rowsMarginLeft = getWidth() * 0.08f;
        rowsMarginRight = getWidth() * 0.03f;
    }

    @Override
    public float getXAxisPos(int frequency) {
        int start = Util.START_24GHZ_BAND - 5;
        float margin = rowsMarginLeft + rowsMarginRight;
        int relFreq = frequency - start;
        int bandWidth = Util.END_24GHZ_BAND - start;
        float mghzWidth = (innerRect.right - innerRect.left - margin) / bandWidth;

        return innerRect.left + rowsMarginLeft + mghzWidth * relFreq;
    }

    @Override
    protected void drawXAxisLabelsAndLines(Canvas canvas) {
        for (Entry<Integer, Integer> entry : Util.CHANNELS_24GHZ_BAND.entrySet()) {
            float posX = getXAxisPos(entry.getKey());
            canvas.drawLine(posX, innerRect.bottom, posX, innerRect.top, linesPaint);
            canvas.drawText(Integer.toString(entry.getValue()), posX, getHeight(), xLabelsPaint);
        }
    }

    @Override
    protected void drawSSIDLabels(Canvas canvas) {
        for (WLANDiagramItem wdi : wlans) {
            drawSSIDLabel(canvas, wdi, wdi.SSID);
        }
    }
}