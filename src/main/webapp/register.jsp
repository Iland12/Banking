<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />

    <title>Iland Bank</title>

    <!-- Tailwind CSS v4 -->
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>

    <!-- CDN link for Font Awesome -->
    <link
      rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.3.1/css/all.min.css"
    />

    <!-- Fonts link from Google Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com" />
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
    <link
      href="https://fonts.googleapis.com/css2?family=Bebas+Neue&family=Oswald:wght@200..700&family=Pacifico&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap"
      rel="stylesheet"
    />

    <!-- Favicon -->
    <link rel="icon" href="logo.svg" type="image/svg+xml" />
    <!-- Custome Design Tokens -->
    <style type="text/tailwindcss">
      @theme {
        /* Surface - Backgrounds */
        --color-surface-primary: #1b1a1f;
        --color-surface-secondary: #29292a;

        /* Accent - Highlight and Branding */
        --color-accent-primary: #fa5606;
        --color-accent-secondary: #8eadb1;

        /* Content - Typography */
        --color-content-primary: #e8f8fc;
        --color-content-secondary: #a7a2a4;

        /* Font - Font name */
        --font-poppins: "Poppins", sans-serif;
        --font-bebas: "Bebas Neue", sans-serif;
        --font-oswald: "Oswald", sans-serif;
        --font-pacifico: "Pacifico", sans-serif;
      }
    </style>
  </head>
  <body class="bg-surface-primary text-content-primary">
    <div class="min-h-dvh">
      <main class="flex px-25 pb-15 overflow-hidden">
        <!-- Left-Section -->
        <section class="w-full pt-8">
          <!-- LOGO -->
          <header>
            <div>
              <div class="flex items-center space-x-10">
                <a href="#" class="flex items-center gap-2 font-bold text-2xl">
                  <div class="flex items-center w-8 h-8">
                    <img
                      src="/src/main/webapp/IMG/logo.svg"
                      alt="logo"
                      width="100%"
                      height="100%"
                    />
                  </div>
                  <h1 class="h-fit pr-10 border-r border-content-secondary/50">
                    Iland Bank
                  </h1>
                </a>

                <p>Secure • Trusted • Always With You</p>
              </div>

              <!-- Header Content -->
              <div class="space-y-3 mt-7">
                <h2 class="text-5xl font-bold">
                  Join Iland Bank <br />
                  for a <span class="text-accent-primary">Smarter</span> Future
                </h2>
                <p class="text-content-secondary font-semibold">
                  Open your account today and experience <br />
                  modern bankinf at your fingertips.
                </p>

                <p class="w-20 h-1 rounded-full bg-accent-primary"></p>
              </div>

              <!-- IMAGE -->
              <div class="w-150 h-60">
                <img src="logo.svg" alt="pic" class="w-full h-full" />
              </div>

              <!-- Service -->
              <div class="mt-10 flex justify-between">
                <div
                  class="h-fit flex items-center gap-3 px-10 whitespace-nowrap border-r border-content-secondary/50"
                >
                  <div
                    class="bg-linear-to-tl from-surface-secondary/30 from-75% to-accent-primary/80 to-100% rounded-full p-px"
                  >
                    <div
                      class="w-12 aspect-square rounded-full grid place-content-center text-2xl text-accent-primary bg-surface-secondary/80"
                    >
                      <i class="fa-solid fa-shield"></i>
                    </div>
                  </div>

                  <p class="text-sm">
                    Bank-Grade <br />
                    Security
                  </p>
                </div>
                <div
                  class="h-fit flex items-center gap-3 px-10 whitespace-nowrap border-r border-content-secondary/50"
                >
                  <div
                    class="bg-linear-to-tl from-surface-secondary/30 from-75% to-accent-primary/80 to-100% rounded-full p-px"
                  >
                    <div
                      class="w-12 aspect-square rounded-full grid place-content-center text-2xl text-accent-primary bg-surface-secondary/80"
                    >
                      <i class="fa-solid fa-bolt"></i>
                    </div>
                  </div>
                  <p class="text-sm">
                    Instant <br />
                    Transactions
                  </p>
                </div>

                <div
                  class="h-fit flex items-center gap-3 px-10 whitespace-nowrap"
                >
                  <div
                    class="bg-linear-to-tl from-surface-secondary/30 from-75% to-accent-primary/80 to-100% rounded-full p-px"
                  >
                    <div
                      class="w-12 aspect-square rounded-full grid place-content-center text-2xl text-accent-primary bg-surface-secondary/80"
                    >
                      <i class="fa-solid fa-headset"></i>
                    </div>
                  </div>
                  <p class="text-sm">
                    24/7 <br />
                    Support
                  </p>
                </div>
              </div>
            </div>
          </header>
        </section>

        <!-- Right-Section -->
        <section class="relative flex justify-center items-center pt-15 w-full">
          <div
            class="brightness-125 saturate-200 mask-b-to-70% w-[62rem] h-[62rem] absolute -top-[23%] -right-[55%] z-0"
          >
            <img src="globe.svg" alt="img" width="100%" height="100%" />
          </div>
          <div
            class="relative z-10 bg-linear-to-tl from-accent-primary/35 via-surface-primary/10 via-20% to-content-primary/50 backdrop-blur-sm saturate-150 to-150% p-px rounded-lg overflow-hidden shadow-[inset_0_0_10px_var(--color-surface-primary),0_0_10px_var(--color-surface-primary)] before:content-[''] before:absolute before:top-[25%] before:w-3 before:h-50 before:rounded-full before:bg-content-primary/80 before:z-0 before:blur-lg"
          >
            <!-- Border Form card -->
            <div class="absolute z-0 inset-0">
              <div
                class="bg-content-primary w-10 h-10 blur-xl absolute top-0 left-0"
              ></div>
              <div
                class="bg-accent-primary w-5 h-10 blur-xl absolute bottom-20 left-0"
              ></div>
              <div
                class="bg-content-primary w-30 h-2 blur-lg absolute bottom-0 left-[10%]"
              ></div>
              <div
                class="bg-content-primary w-30 h-2 blur-lg absolute top-0 left-[25%]"
              ></div>
              <div
                class="bg-content-primary w-2 h-50 blur-lg absolute top-[40%] right-0"
              ></div>
              <div
                class="bg-accent-primary w-50 h-5 blur-xl absolute bottom-0 right-0"
              ></div>
            </div>

            <!-- Card -->
            <div
              class="relative z-20 bg-surface-primary/85 py-8 px-10 rounded-lg overflow-hidden"
            >
              <!-- Card Header -->
              <div>
                <p class="w-15 h-1.5 mb-2 rounded-full bg-accent-primary"></p>

                <h2 class="text-3xl font-bold">Create Your Account</h2>
                <p class="text-content-secondary">
                  It's quick and easy. Get started with Iland Bank.
                </p>
              </div>

              <!-- Form Input -->
              <form
                action="registrationServlet"
                method="post"
                class="mt-5 space-y-3"
              >
                <!-- Name -->
                <div
                  class="relative inset-0 p-px rounded-lg border border-content-secondary/8 overflow-hidden"
                >
                  <div class="absolute -z-10 inset-0">
                    <div
                      class="absolute left-4 bg-content-primary/80 blur-lg w-8 h-full"
                    ></div>
                    <div
                      class="absolute left-50 bg-content-primary/80 blur-xl w-10 h-full"
                    ></div>
                  </div>

                  <div
                    class="bg-[#212027] backdrop-blur-xl rounded-lg flex h-8 justify-between items-center px-2"
                  >
                    <input
                      type="text"
                      id="name"
                      name="name"
                      placeholder="Full Name"
                      required
                      class="outline-none w-full px-2"
                    />
                    <label for="name"><i class="fa-solid fa-user"></i></label>
                  </div>
                </div>

                <!-- Email -->
                <div
                  class="relative inset-0 p-px rounded-lg border border-content-secondary/8 overflow-hidden"
                >
                  <div class="absolute -z-10 inset-0">
                    <div
                      class="absolute left-4 bg-content-primary/80 blur-lg w-8 h-full"
                    ></div>
                    <div
                      class="absolute left-50 bg-content-primary/80 blur-xl w-10 h-full"
                    ></div>
                  </div>

                  <div
                    class="bg-[#212027] backdrop-blur-xl rounded-lg flex h-8 justify-between items-center px-2"
                  >
                    <input
                      type="text"
                      id="email"
                      name="email"
                      placeholder="Email"
                      required
                      class="outline-none w-full px-2"
                    />
                    <label for="email"
                      ><i class="fa-solid fa-envelope"></i
                    ></label>
                  </div>
                </div>

                <!-- Phone -->
                <div
                  class="relative inset-0 p-px rounded-lg border border-content-secondary/8 overflow-hidden"
                >
                  <div class="absolute -z-10 inset-0">
                    <div
                      class="absolute left-4 bg-content-primary/80 blur-lg w-8 h-full"
                    ></div>
                    <div
                      class="absolute left-50 bg-content-primary/80 blur-xl w-10 h-full"
                    ></div>
                  </div>

                  <div
                    class="bg-[#212027] backdrop-blur-xl rounded-lg flex h-8 justify-between items-center px-2"
                  >
                    <input
                      type="tel"
                      id="phone"
                      name="phone"
                      placeholder="Phone"
                      required
                      class="outline-none w-full px-2"
                    />
                    <label for="phone"><i class="fa-solid fa-phone"></i></label>
                  </div>
                </div>
                <!-- Password -->
                <div
                  class="relative inset-0 p-px rounded-lg border border-content-secondary/8 overflow-hidden"
                >
                  <div class="absolute -z-10 inset-0">
                    <div
                      class="absolute left-4 bg-content-primary/80 blur-lg w-8 h-full"
                    ></div>
                    <div
                      class="absolute left-50 bg-content-primary/80 blur-xl w-10 h-full"
                    ></div>
                  </div>

                  <div
                    class="bg-[#212027] backdrop-blur-xl rounded-lg flex h-8 justify-between items-center px-2"
                  >
                    <input
                      type="password"
                      id="password"
                      name="password"
                      placeholder="Password"
                      required
                      class="outline-none w-full px-2"
                    />
                    <label for="password"
                      ><i class="fa-solid fa-eye"></i
                    ></label>
                  </div>
                </div>

                <!-- Agreed CheckBox -->
                <div class="flex items-center gap-1.5">
                  <div class="pb-px">
                    <input
                      type="checkbox"
                      id="check"
                      name="check"
                      required
                      class="w-2.5 h-2.5 accent-accent-primary"
                    />
                  </div>
                  <label for="check" class="text-sm"
                    >I agree to the
                    <span class="text-accent-primary"
                      >Terms and Conditions</span
                    >
                    and
                    <span class="text-accent-primary">Privacy Policy</span>
                  </label>
                </div>

                <!-- Submit Button -->
                <button
                  type="submit"
                  class="w-full h-8 flex justify-center items-center bg-accent-primary rounded-lg cursor-pointer"
                >
                  <div
                    class="flex items-center gap-2 text-surface-primary font-bold"
                  >
                    Create Account <i class="fa-solid fa-arrow-right"></i>
                  </div>
                </button>

                <!-- or signup with -->
                <div class="flex items-center gap-1">
                  <div
                    class="w-full h-1 border-t border-content-secondary/30"
                  ></div>
                  <div class="w-full text-center pb-1 text-sm">
                    or continue with
                  </div>
                  <div
                    class="w-full h-1 border-t border-content-secondary/30"
                  ></div>
                </div>

                <!-- Google -->
                <div
                  class="relative inset-0 p-px rounded-lg border border-content-secondary/8 overflow-hidden"
                >
                  <div class="absolute -z-10 inset-0">
                    <div
                      class="absolute left-4 bg-content-primary/80 blur-lg w-8 h-full"
                    ></div>
                    <div
                      class="absolute left-50 bg-content-primary/80 blur-xl w-10 h-full"
                    ></div>
                  </div>

                  <a
                    href="#"
                    class="bg-[#212027] backdrop-blur-xl rounded-lg flex h-8 justify-center items-center gap-3 px-2"
                  >
                    <span>Continue with</span>
                    <div class="w-5 h-5">
                      <img src="google.svg" alt="icon" />
                    </div>
                  </a>
                </div>

                <!-- Already have an account? -->
                <div class="text-xs flex justify-center gap-2">
                  <p>Already have an account?</p>
                  <a href="login.jsp" class="text-accent-primary font-semibold">
                    Sign in <i class="fa-solid fa-arrow-right"></i>
                  </a>
                </div>
              </form>
            </div>
          </div>
        </section>
      </main>

      <!-- Footer -->
      <div>
        <!-- Horizontal line -->
        <div class="w-full h-1 border-t border-content-secondary/30"></div>

        <div
          class="flex justify-between px-20 pt-3 pb-7 bg-surface-primary text-sm font-light"
        >
          <div>
            <h3>
              &copy; 2026 <span class="font-semibold">Iland Bank</span>. All
              rights reserved.
            </h3>
          </div>
          <div>
            <ul class="flex items-center">
              <li class="border-r border-content-primary/50 px-4">
                Privacy Policy
              </li>
              <li class="border-r border-content-primary/50 px-4">
                Terms of Service
              </li>
              <li class="pl-4">Cookie Settings</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  </body>
</html>
