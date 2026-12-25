package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi;
import com.android.systemui.R;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AmbientVolumeLayout extends LinearLayout implements AmbientVolumeUi {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ImageView mExpandIcon;
    public boolean mExpandable;
    public boolean mExpanded;
    public int mLaunchSourceId;
    public AmbientVolumeUi.AmbientVolumeUiListener mListener;
    public final HashBiMap mSideToSliderMap;
    public final AmbientVolumeLayout$$ExternalSyntheticLambda0 mSliderOnChangeListener;
    public HearingDevicesUiEventLogger mUiEventLogger;
    public final ImageView mVolumeIcon;

    public AmbientVolumeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSideToSliderMap = HashBiMap.create();
        this.mExpandable = true;
        this.mExpanded = false;
        AmbientVolumeLayout$$ExternalSyntheticLambda0 ambientVolumeLayout$$ExternalSyntheticLambda0 = new AmbientVolumeLayout$$ExternalSyntheticLambda0();
        ambientVolumeLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSliderOnChangeListener = ambientVolumeLayout$$ExternalSyntheticLambda0;
        LinearLayout.inflate(context, R.layout.hearing_device_ambient_volume_layout, this);
        ImageView imageView = (ImageView) requireViewById(R.id.ambient_volume_icon);
        this.mVolumeIcon = imageView;
        imageView.setImageResource(R.drawable.ic_ambient_volume);
        updateVolumeIcon();
        ImageView imageView2 = (ImageView) requireViewById(R.id.ambient_expand_icon);
        this.mExpandIcon = imageView2;
        AmbientVolumeLayout$$ExternalSyntheticLambda4 ambientVolumeLayout$$ExternalSyntheticLambda4 = new AmbientVolumeLayout$$ExternalSyntheticLambda4();
        ambientVolumeLayout$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(ambientVolumeLayout$$ExternalSyntheticLambda4);
        updateExpandIcon();
    }

    public final void createSlider(int i) {
        int i2;
        int i3;
        if (this.mSideToSliderMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        if (i == 0) {
            i2 = R.string.hearing_devices_ambient_control_left;
            i3 = R.string.hearing_devices_ambient_control_left_description;
        } else if (i == 1) {
            i2 = R.string.hearing_devices_ambient_control_right;
            i3 = R.string.hearing_devices_ambient_control_right_description;
        } else {
            i2 = 0;
            i3 = R.string.hearing_devices_ambient_control_description;
        }
        String string = i2 != 0 ? ((LinearLayout) this).mContext.getString(i2) : null;
        String string2 = ((LinearLayout) this).mContext.getString(i3);
        AmbientVolumeSlider ambientVolumeSlider = new AmbientVolumeSlider(((LinearLayout) this).mContext);
        ambientVolumeSlider.setTitle(string);
        ambientVolumeSlider.setContentDescription(string);
        ambientVolumeSlider.setSliderContentDescription(string2);
        AmbientVolumeLayout$$ExternalSyntheticLambda0 ambientVolumeLayout$$ExternalSyntheticLambda0 = this.mSliderOnChangeListener;
        if (ambientVolumeLayout$$ExternalSyntheticLambda0 != null) {
            ambientVolumeSlider.mChangeListeners.add(ambientVolumeLayout$$ExternalSyntheticLambda0);
        }
        AmbientVolumeLayout$$ExternalSyntheticLambda3 ambientVolumeLayout$$ExternalSyntheticLambda3 = new AmbientVolumeLayout$$ExternalSyntheticLambda3();
        ambientVolumeLayout$$ExternalSyntheticLambda3.f$0 = this;
        ambientVolumeLayout$$ExternalSyntheticLambda3.f$1 = i;
        ambientVolumeLayout$$ExternalSyntheticLambda3.f$2 = ambientVolumeSlider;
        VarHandle.storeStoreFence();
        ambientVolumeSlider.setOnMuteIconClickListener(ambientVolumeLayout$$ExternalSyntheticLambda3);
        this.mSideToSliderMap.put(Integer.valueOf(i), ambientVolumeSlider);
    }

    public ImageView getExpandIcon() {
        return this.mExpandIcon;
    }

    public final int getSliderMuteState(int i) {
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) this.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider == null) {
            return 2;
        }
        return ambientVolumeSlider.getMuteState();
    }

    public Map<Integer, AmbientVolumeSlider> getSliders() {
        return this.mSideToSliderMap;
    }

    public ImageView getVolumeIcon() {
        return this.mVolumeIcon;
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi, com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    public void setControlExpandable(boolean z) {
        if (this.mExpandable != z) {
            this.mExpandable = z;
            if (!z) {
                setControlExpanded(false);
            }
            updateExpandIcon();
        }
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi, com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    public void setControlExpanded(boolean z) {
        if (this.mExpanded != z) {
            this.mExpanded = z;
            updateExpandIcon();
            HashBiMap hashBiMap = this.mSideToSliderMap;
            AmbientVolumeLayout$$ExternalSyntheticLambda1 ambientVolumeLayout$$ExternalSyntheticLambda1 = new AmbientVolumeLayout$$ExternalSyntheticLambda1(0);
            ambientVolumeLayout$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            hashBiMap.forEach(ambientVolumeLayout$$ExternalSyntheticLambda1);
            updateVolumeIcon();
        }
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi
    public void setListener(AmbientVolumeUi.AmbientVolumeUiListener ambientVolumeUiListener) {
        this.mListener = ambientVolumeUiListener;
    }

    public final void setSliderMuteState(int i, int i2) {
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) this.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider != null) {
            ambientVolumeSlider.setMuteState(i2);
            updateMuteStateFromSide(i);
        }
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi, com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi
    public void setupSliders(Set<Integer> set) {
        AmbientVolumeLayout$$ExternalSyntheticLambda2 ambientVolumeLayout$$ExternalSyntheticLambda2 = new AmbientVolumeLayout$$ExternalSyntheticLambda2();
        ambientVolumeLayout$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        set.forEach(ambientVolumeLayout$$ExternalSyntheticLambda2);
        createSlider(999);
        LinearLayout linearLayout = (LinearLayout) requireViewById(R.id.ambient_control_container);
        linearLayout.removeAllViews();
        if (!this.mSideToSliderMap.isEmpty()) {
            for (Integer num : ExpandableControlUi.VALID_SIDES) {
                num.getClass();
                AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) this.mSideToSliderMap.get(num);
                if (ambientVolumeSlider != null) {
                    linearLayout.addView(ambientVolumeSlider);
                }
            }
        }
        HashBiMap hashBiMap = this.mSideToSliderMap;
        AmbientVolumeLayout$$ExternalSyntheticLambda1 ambientVolumeLayout$$ExternalSyntheticLambda1 = new AmbientVolumeLayout$$ExternalSyntheticLambda1(0);
        ambientVolumeLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        hashBiMap.forEach(ambientVolumeLayout$$ExternalSyntheticLambda1);
        updateVolumeIcon();
    }

    public final void updateExpandIcon() {
        this.mExpandIcon.setVisibility(this.mExpandable ? 0 : 8);
        this.mExpandIcon.setRotation(this.mExpanded ? 180.0f : 0.0f);
        if (this.mExpandable) {
            this.mExpandIcon.setContentDescription(((LinearLayout) this).mContext.getString(this.mExpanded ? R.string.hearing_devices_ambient_collapse_controls : R.string.hearing_devices_ambient_expand_controls));
        } else {
            this.mExpandIcon.setContentDescription(null);
        }
    }

    public final void updateMuteStateFromSide(int i) {
        HashBiMap hashBiMap = this.mSideToSliderMap;
        final int i2 = 1;
        if (i == 999) {
            AmbientVolumeLayout$$ExternalSyntheticLambda1 ambientVolumeLayout$$ExternalSyntheticLambda1 = new AmbientVolumeLayout$$ExternalSyntheticLambda1(1);
            ambientVolumeLayout$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            hashBiMap.forEach(ambientVolumeLayout$$ExternalSyntheticLambda1);
        } else {
            AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) hashBiMap.get(999);
            if (ambientVolumeSlider != null) {
                final int i3 = 0;
                boolean zAllMatch = this.mSideToSliderMap.entrySet().stream().filter(new Predicate() { // from class: com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout$$ExternalSyntheticLambda6
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        switch (i3) {
                            case 0:
                                int i4 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            case 1:
                                int i5 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 2) {
                                    break;
                                }
                                break;
                            case 2:
                                int i6 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            default:
                                int i7 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 1) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }).allMatch(new Predicate() { // from class: com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout$$ExternalSyntheticLambda6
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        switch (i2) {
                            case 0:
                                int i4 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            case 1:
                                int i5 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 2) {
                                    break;
                                }
                                break;
                            case 2:
                                int i6 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            default:
                                int i7 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 1) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                });
                final int i4 = 2;
                final int i5 = 3;
                boolean zAllMatch2 = this.mSideToSliderMap.entrySet().stream().filter(new Predicate() { // from class: com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout$$ExternalSyntheticLambda6
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        switch (i4) {
                            case 0:
                                int i42 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            case 1:
                                int i52 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 2) {
                                    break;
                                }
                                break;
                            case 2:
                                int i6 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            default:
                                int i7 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 1) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }).allMatch(new Predicate() { // from class: com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout$$ExternalSyntheticLambda6
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        switch (i5) {
                            case 0:
                                int i42 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            case 1:
                                int i52 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 2) {
                                    break;
                                }
                                break;
                            case 2:
                                int i6 = AmbientVolumeLayout.$r8$clinit;
                                if (((Integer) entry.getKey()).intValue() != 999) {
                                    break;
                                }
                                break;
                            default:
                                int i7 = AmbientVolumeLayout.$r8$clinit;
                                if (((AmbientVolumeSlider) entry.getValue()).getMuteState() == 1) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                });
                if (zAllMatch) {
                    ambientVolumeSlider.setMuteState(2);
                } else if (zAllMatch2) {
                    ambientVolumeSlider.setMuteState(1);
                } else {
                    ambientVolumeSlider.setMuteState(0);
                }
            }
        }
        updateVolumeIcon();
    }

    public final void updateVolumeIcon() {
        int volumeLevel;
        int volumeLevel2;
        boolean z = this.mExpanded;
        HashBiMap hashBiMap = this.mSideToSliderMap;
        if (z) {
            AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) hashBiMap.get(0);
            AmbientVolumeSlider ambientVolumeSlider2 = (AmbientVolumeSlider) this.mSideToSliderMap.get(1);
            volumeLevel = ambientVolumeSlider == null ? 0 : ambientVolumeSlider.getVolumeLevel();
            volumeLevel2 = ambientVolumeSlider2 == null ? 0 : ambientVolumeSlider2.getVolumeLevel();
        } else {
            AmbientVolumeSlider ambientVolumeSlider3 = (AmbientVolumeSlider) hashBiMap.get(999);
            volumeLevel = ambientVolumeSlider3 == null ? 0 : ambientVolumeSlider3.getVolumeLevel();
            volumeLevel2 = volumeLevel;
        }
        this.mVolumeIcon.setImageLevel(Math.min(Math.max((volumeLevel * 5) + volumeLevel2, 0), 24));
    }

    public AmbientVolumeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AmbientVolumeLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public AmbientVolumeLayout(Context context) {
        this(context, null);
    }
}
