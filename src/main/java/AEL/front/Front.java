package AEL.front;


import AEL.session.UserSession;

public class Front implements FtBase{
    private final FtBase[] frontsParts;


    public Front(FtBase...frontsParts) {
        this.frontsParts =frontsParts;
    }
@Override
    public void start(UserSession userSession)throws Exception{
    for (FtBase front : frontsParts) {
        front.start(UserSession.INSTANCE);
    }

    }
}
