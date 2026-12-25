package com.oplus.systemui.qs.base.seek;

import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnSeekBarChangeListenerWrapper implements COUIVerticalSeekBar.OnSeekBarChangeListener {
    private final Set<COUIVerticalSeekBar.OnSeekBarChangeListener> list = new LinkedHashSet();

    public final void addListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (onSeekBarChangeListener != null) {
            this.list.add(onSeekBarChangeListener);
        }
    }

    public final boolean isEmpty() {
        return this.list.isEmpty();
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z) {
        Iterator<T> it = this.list.iterator();
        while (it.hasNext()) {
            ((COUIVerticalSeekBar.OnSeekBarChangeListener) it.next()).onProgressChanged(cOUIVerticalSeekBar, i, z);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        Iterator<T> it = this.list.iterator();
        while (it.hasNext()) {
            ((COUIVerticalSeekBar.OnSeekBarChangeListener) it.next()).onStartTrackingTouch(cOUIVerticalSeekBar);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        Iterator<T> it = this.list.iterator();
        while (it.hasNext()) {
            ((COUIVerticalSeekBar.OnSeekBarChangeListener) it.next()).onStopTrackingTouch(cOUIVerticalSeekBar);
        }
    }

    public final void removeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (onSeekBarChangeListener != null) {
            this.list.remove(onSeekBarChangeListener);
        }
    }
}
