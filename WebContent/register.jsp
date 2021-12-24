<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="style/Q2.css" type="text/css" rel="stylesheet">
</head>
<body>
	<div class="container">
		<a href="index.html"><span class="cross">&#10006;</span></a>
		<form action="RegisterServlet" method="post">
			
			<div class="title">
            	<div class="h3">Talk</div>
            	<div class="h2">Create Account</div>
            </div>
            
            <div style="color:red; margin-left: 10%">${error}</div>
            
            <div class="session">
                <div><input class="in" type="email" name="email" placeholder="someone@example.com" value="${bean.userEmail}"></div>
            </div>
            <div class="session">
                <div><input class="in" name="password" type="password" placeholder="Create password" value="${bean.userPassword }"></div>
            </div>
            <div class="session">
                <div><input class="in" name="confirm" type="password" value="${bean.userConpass }" placeholder="Confirm password"></div>
            </div>
            <div class="session">
                <div><input class="in" name="name" type="text" value="${bean.userName }" placeholder="User Name"></div>
            </div>
            
            <div class="session">
                <div>
                	<label class="label">Age</label>
                	<select class="sel" name="age" value="${bean.age }">
						<option>1</option>
						<option>2</option>
						<option>3</option>
						<option>4</option>
						<option>5</option>
						<option>6</option>
						<option>7</option>
						<option>8</option>
						<option>9</option>
						<option>10</option>
						<option>11</option>
						<option>12</option>
						<option>13</option>
						<option>14</option>
						<option>15</option>
						<option>16</option>
						<option>17</option>
						<option>18</option>
						<option>19</option>
						<option>20</option>
						<option>21</option>
						<option>22</option>
						<option>23</option>
						<option>24</option>
						<option>25</option>
						<option>26</option>
						<option>27</option>
						<option>28</option>
						<option>29</option>
						<option>30</option>
						<option>31</option>
						<option>32</option>
						<option>33</option>
						<option>34</option>
						<option>35</option>
						<option>36</option>
						<option>37</option>
						<option>38</option>
						<option>39</option>
						<option>40</option>
						<option>41</option>
						<option>42</option>
						<option>43</option>
						<option>44</option>
						<option>45</option>
						<option>46</option>
						<option>47</option>
						<option>48</option>
						<option>49</option>
						<option>50</option>
						<option>51</option>
						<option>52</option>
						<option>53</option>
						<option>54</option>
						<option>55</option>
						<option>56</option>
						<option>57</option>
						<option>58</option>
						<option>59</option>
						<option>60</option>
						<option>61</option>
						<option>62</option>
						<option>63</option>
						<option>64</option>
						<option>65</option>
						<option>66</option>
						<option>67</option>
						<option>68</option>
						<option>69</option>
						<option>70</option>
						<option>71</option>
						<option>72</option>
						<option>73</option>
						<option>74</option>
						<option>75</option>
						<option>76</option>
						<option>77</option>
						<option>78</option>
						<option>79</option>
						<option>80</option>
						<option>81</option>
						<option>82</option>
						<option>83</option>
						<option>84</option>
						<option>85</option>
						<option>86</option>
						<option>87</option>
						<option>88</option>
						<option>89</option>
						<option>90</option>
						<option>91</option>
						<option>92</option>
						<option>93</option>
						<option>94</option>
						<option>95</option>
						<option>96</option>
						<option>97</option>
						<option>98</option>
						<option>99</option>
						<option>100</option>
					</select>
					<label class="label">Gender</label>
                	<select class="sel" name="gender" value="${bean.gender }">
						<option>Male</option>
						<option>Female</option>
						<option>Custom</option>
						<option>Confidential</option>
					</select>
                </div>
            </div>
            
            <div class="session">
                <p class="p1">Already have an account?</p><a href="login.jsp">Login</a>
                <button class="button" type="submit"><span>Register</span></button>
            </div>
		</form>
	</div>
	<div class="footer">&copy;&nbsp;Coders 2019</div>
</body>
</html>