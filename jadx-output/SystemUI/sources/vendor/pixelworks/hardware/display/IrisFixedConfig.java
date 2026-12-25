package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IrisFixedConfig implements Parcelable {
    public static final Parcelable.Creator<IrisFixedConfig> CREATOR = new AnonymousClass1();
    public int activeTask;
    public int captureDisable;
    public int clientCompRequest;
    public int dualChannel;
    public int dualPreload;
    public int dualPrepare;
    public int emvGameId;
    public int emvMvdId;
    public int gameMode;
    public int hdrFormal;
    public int[] hdrLut;
    public int hdrRequest;
    public int inMemcState;
    public int inOsdSwitch;
    public int memcEnable;
    public int memcLevel;
    public int memcToPt;
    public int memcVideoLayer;
    public int metadataDone;
    public int motionLayerIdUsing;
    public int movingLayer;
    public int pqSwitchType;
    public int[] reserved;
    public int testOption;
    public int videoFps;
    public int videoInMemory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.IrisFixedConfig$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            IrisFixedConfig irisFixedConfig = new IrisFixedConfig();
            irisFixedConfig.hdrFormal = 0;
            irisFixedConfig.memcEnable = 0;
            irisFixedConfig.memcLevel = 0;
            irisFixedConfig.dualChannel = 0;
            irisFixedConfig.movingLayer = 0;
            irisFixedConfig.memcVideoLayer = 0;
            irisFixedConfig.inMemcState = 0;
            irisFixedConfig.videoFps = 0;
            irisFixedConfig.videoInMemory = 0;
            irisFixedConfig.gameMode = 0;
            irisFixedConfig.captureDisable = 0;
            irisFixedConfig.dualPrepare = 0;
            irisFixedConfig.inOsdSwitch = 0;
            irisFixedConfig.dualPreload = 0;
            irisFixedConfig.metadataDone = 0;
            irisFixedConfig.memcToPt = 0;
            irisFixedConfig.clientCompRequest = 0;
            irisFixedConfig.hdrRequest = 0;
            irisFixedConfig.motionLayerIdUsing = 0;
            irisFixedConfig.testOption = 0;
            irisFixedConfig.activeTask = 0;
            irisFixedConfig.emvMvdId = 0;
            irisFixedConfig.emvGameId = 0;
            irisFixedConfig.pqSwitchType = 0;
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    irisFixedConfig.hdrFormal = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        irisFixedConfig.hdrLut = parcel.createIntArray();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            irisFixedConfig.memcEnable = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                irisFixedConfig.memcLevel = parcel.readInt();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    irisFixedConfig.dualChannel = parcel.readInt();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        irisFixedConfig.movingLayer = parcel.readInt();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            irisFixedConfig.memcVideoLayer = parcel.readInt();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                irisFixedConfig.inMemcState = parcel.readInt();
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    irisFixedConfig.videoFps = parcel.readInt();
                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                        irisFixedConfig.videoInMemory = parcel.readInt();
                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                            irisFixedConfig.gameMode = parcel.readInt();
                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                irisFixedConfig.captureDisable = parcel.readInt();
                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                    irisFixedConfig.dualPrepare = parcel.readInt();
                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                        irisFixedConfig.inOsdSwitch = parcel.readInt();
                                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                                            irisFixedConfig.dualPreload = parcel.readInt();
                                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                                irisFixedConfig.metadataDone = parcel.readInt();
                                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                                    irisFixedConfig.memcToPt = parcel.readInt();
                                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                                        irisFixedConfig.clientCompRequest = parcel.readInt();
                                                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                                                            irisFixedConfig.hdrRequest = parcel.readInt();
                                                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                irisFixedConfig.motionLayerIdUsing = parcel.readInt();
                                                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                    irisFixedConfig.testOption = parcel.readInt();
                                                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                        irisFixedConfig.activeTask = parcel.readInt();
                                                                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                            irisFixedConfig.emvMvdId = parcel.readInt();
                                                                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                                irisFixedConfig.emvGameId = parcel.readInt();
                                                                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                                    irisFixedConfig.pqSwitchType = parcel.readInt();
                                                                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                                        irisFixedConfig.reserved = parcel.createIntArray();
                                                                                                                        if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                                            return null;
                                                                                                                        }
                                                                                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                                        return null;
                                                                                                                    }
                                                                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                                    return null;
                                                                                                                }
                                                                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                                return null;
                                                                                                            }
                                                                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                            return null;
                                                                                                        }
                                                                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                        return null;
                                                                                                    }
                                                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                    return null;
                                                                                                }
                                                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                return null;
                                                                                            }
                                                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                            return null;
                                                                                        }
                                                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                        return null;
                                                                                    }
                                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                    return null;
                                                                                }
                                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                return null;
                                                                            }
                                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                            return null;
                                                                        }
                                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                        return null;
                                                                    }
                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                    return null;
                                                                }
                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                return null;
                                                            }
                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                            return null;
                                                        }
                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                        return null;
                                                    }
                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                    return null;
                                                }
                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                return null;
                                            }
                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                            return null;
                                        }
                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                        return null;
                                    }
                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                parcel.setDataPosition(iDataPosition + i);
                return irisFixedConfig;
            } catch (Throwable th) {
                if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                parcel.setDataPosition(iDataPosition + i);
                throw th;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new IrisFixedConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getStability() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.hdrFormal);
        parcel.writeIntArray(this.hdrLut);
        parcel.writeInt(this.memcEnable);
        parcel.writeInt(this.memcLevel);
        parcel.writeInt(this.dualChannel);
        parcel.writeInt(this.movingLayer);
        parcel.writeInt(this.memcVideoLayer);
        parcel.writeInt(this.inMemcState);
        parcel.writeInt(this.videoFps);
        parcel.writeInt(this.videoInMemory);
        parcel.writeInt(this.gameMode);
        parcel.writeInt(this.captureDisable);
        parcel.writeInt(this.dualPrepare);
        parcel.writeInt(this.inOsdSwitch);
        parcel.writeInt(this.dualPreload);
        parcel.writeInt(this.metadataDone);
        parcel.writeInt(this.memcToPt);
        parcel.writeInt(this.clientCompRequest);
        parcel.writeInt(this.hdrRequest);
        parcel.writeInt(this.motionLayerIdUsing);
        parcel.writeInt(this.testOption);
        parcel.writeInt(this.activeTask);
        parcel.writeInt(this.emvMvdId);
        parcel.writeInt(this.emvGameId);
        parcel.writeInt(this.pqSwitchType);
        parcel.writeIntArray(this.reserved);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
