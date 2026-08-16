# BE14 점프 투 스프링부트 3-14 과제 제출용

## 직접 구현한 백엔드 요구사항

* [x] **기존 기능 스스로 되살려보기**
* [x] **답변 페이징 및 정렬 기능 추가**
* [x] **댓글 기능 추가**
* [x] **카테고리 추가**
* [x] **비밀번호 찾기 및 변경 기능 추가**
* [x] **프로필 화면 구현**
* [] **최근 답변과 최근 댓글 순으로 노출시키기**
* [x] **조회 수 표시하기**
* [x] **소셜 미디어 로그인 기능 구현**
* [x] **마크다운 에디터 적용**

## LLM에게 부탁한 프론트엔드 요구 사항

모든 사항은 최대한 백엔드의 구현 사항을 
간결하고 리소스를 많이 사용하지 않도록 미니멀하게 구현.

* [x] React 기반 HTML 및 JSX 구현.
* [x] 질문글 구현.
* [x] 질문에 대한 답변글 구현.
* [x] 질문 댓글 구현.
* [x] 답변 댓글 구현.
* [x] 대댓글 구현.
* [x] 프로필 화면 구현.
* [x] 회원가입 페이지 구현.
* [x] 로그인 페이지 구현.
* [x] 비밀번호 찾기 및 변경 페이지 구현.
* [x] 마크다운 에디터 적용.
* [x] 모든 백엔드 관련 파일 구성 점검 및 리팩토링.

## 관련 정보 및 문제점 모음

* 프론트엔드는 VITE를 통해 구동하는 방식이며, 
    프로젝트 루트 경로의 `frontend` 디렉터리에 모듈이 위치해 있음.
* `http://localhost:5173` 주소를 통해 초기 페이지에 접속할 수 있음.
* 회원가입 페이지에서 모든 정보를 입력해서 가입해보려니,
    `(confirmPassword=비밀번호는 공백일 수 없습니다.)`, 
```log
Uncaught Error: Should not already be working.
    performConcurrentWorkOnRoot React
    workLoop scheduler.development.js:266
    flushWork scheduler.development.js:239
    performWorkUntilDeadline scheduler.development.js:533
    QuestionFormPage QuestionFormPage.jsx:25
    React 11
        commitHookEffectListMount
        invokePassiveEffectMountInDEV
        invokeEffectsInDev
        commitDoubleInvokeEffectsInDEV
        flushPassiveEffectsImpl
        flushPassiveEffects
        commitRootImpl
        commitRoot
        performSyncWorkOnRoot
        flushSyncCallbacks
        ensureRootIsScheduled
2 react-dom.development.js:25742:11
    performConcurrentWorkOnRoot React
    workLoop scheduler.development.js:266
    flushWork scheduler.development.js:239
    performWorkUntilDeadline scheduler.development.js:533
    openPromptSync Prompter.sys.mjs:1042
    alertCheck Prompter.sys.mjs:1364
    QuestionFormPage QuestionFormPage.jsx:25
    React 11
        commitHookEffectListMount
        invokePassiveEffectMountInDEV
        invokeEffectsInDev
        commitDoubleInvokeEffectsInDEV
        flushPassiveEffectsImpl
        flushPassiveEffects
        commitRootImpl
        commitRoot
        performSyncWorkOnRoot
        flushSyncCallbacks
        ensureRootIsScheduled
보안 오류: "http://localhost:5173/signin"의 내용은 "file:///"에 연결할 수 없습니다.
```
라는 오류문과 함께 회원가입을 할 수 없음.
* 로그인하지 않은 상태에서 "질문 등록하기" 버튼을 누르면, 
    로그인을 하지 않았다는 안내 메세지가 뜨지만(어째서인지 두 번 뜸), 
    로그인 페이지가 아닌 글 작성 페이지로 이동함. 
    경로 지정 문제는 내가 스스로 조정해야할 듯?
* 현재 OAuth 로그인 기능은 Google만 구현해둔 상황이나, 
    프론트엔드에는 카카오와 네이버도 넣어져 있음.
    카카오 및 네이버가 필요하다는 요구사항은 없었으니 일단 패스.
* Google OAuth 로그인 버튼을 누르면, 
    `oauth2/authorization/google`로 HTTP 메서드 호출이 가긴 하지만, 
    실제 해당 메서드 호출을 받을 컨트롤러 메서드가 없어서인지, 
    Whitelable Error Page와 500 코드가 반환됨.
