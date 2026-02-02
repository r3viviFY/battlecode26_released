package thread_5_teacher_2;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = -0.4925957393112608;static final double RobotEncoder_0_w_1 = 0.23353890944014874;static final double RobotEncoder_0_w_2 = 0.36202164888764404;static final double RobotEncoder_0_w_3 = 0.16854275008453576;static final double RobotEncoder_0_w_4 = -0.711397406339188;static final double RobotEncoder_0_w_5 = -0.8965820830335791;static final double RobotEncoder_0_w_6 = -0.34188632480988773;static final double RobotEncoder_0_w_7 = -0.5227610257169538;static final double RobotEncoder_0_b_0 = 0.01946041296861896;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            